CREATE TABLE societies (
    id UUID PRIMARY KEY,
    name VARCHAR(140) NOT NULL,
    society_code VARCHAR(40) NOT NULL UNIQUE,
    address VARCHAR(240) NOT NULL,
    city VARCHAR(80) NOT NULL,
    state VARCHAR(80) NOT NULL,
    postal_code VARCHAR(12) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE apartments (
    id UUID PRIMARY KEY,
    society_id UUID NOT NULL REFERENCES societies(id),
    unit_number VARCHAR(24) NOT NULL,
    block_name VARCHAR(40),
    floor_number INTEGER,
    CONSTRAINT uk_apartment_society_unit UNIQUE (society_id, unit_number)
);

CREATE INDEX idx_apartment_society ON apartments(society_id);

CREATE TABLE user_accounts (
    id UUID PRIMARY KEY,
    society_id UUID NOT NULL REFERENCES societies(id),
    apartment_id UUID REFERENCES apartments(id),
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(254) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    role VARCHAR(32) NOT NULL CHECK (role IN ('RESIDENT', 'SOCIETY_ADMIN', 'DELIVERY_PERSONNEL')),
    active BOOLEAN NOT NULL DEFAULT TRUE,
    email_verified BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT ck_resident_requires_apartment CHECK (role <> 'RESIDENT' OR apartment_id IS NOT NULL)
);

CREATE INDEX idx_user_society_role ON user_accounts(society_id, role);

CREATE TABLE parcels (
    id UUID PRIMARY KEY,
    society_id UUID NOT NULL REFERENCES societies(id),
    apartment_id UUID NOT NULL REFERENCES apartments(id),
    tracking_reference VARCHAR(100),
    courier_name VARCHAR(100) NOT NULL,
    sender_name VARCHAR(120),
    recipient_name VARCHAR(120) NOT NULL,
    status VARCHAR(32) NOT NULL CHECK (status IN ('RECEIVED', 'READY_FOR_DELIVERY', 'OUT_FOR_DELIVERY', 'DELIVERED', 'ON_HOLD', 'RETURNED')),
    received_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    registered_by UUID NOT NULL REFERENCES user_accounts(id),
    notes VARCHAR(500)
);

CREATE INDEX idx_parcel_society_status ON parcels(society_id, status);
CREATE INDEX idx_parcel_apartment_received ON parcels(apartment_id, received_at DESC);
CREATE UNIQUE INDEX uk_parcel_society_tracking ON parcels(society_id, tracking_reference)
    WHERE tracking_reference IS NOT NULL;

CREATE TABLE delivery_slots (
    id UUID PRIMARY KEY,
    society_id UUID NOT NULL REFERENCES societies(id),
    starts_at TIMESTAMPTZ NOT NULL,
    ends_at TIMESTAMPTZ NOT NULL,
    capacity INTEGER NOT NULL,
    reserved_count INTEGER NOT NULL DEFAULT 0,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    version BIGINT NOT NULL DEFAULT 0,
    CONSTRAINT ck_slot_time_range CHECK (ends_at > starts_at),
    CONSTRAINT ck_slot_capacity CHECK (capacity > 0),
    CONSTRAINT ck_slot_reserved_count CHECK (reserved_count >= 0 AND reserved_count <= capacity),
    CONSTRAINT uk_slot_society_start_end UNIQUE (society_id, starts_at, ends_at)
);

CREATE INDEX idx_slot_society_start ON delivery_slots(society_id, starts_at);

CREATE TABLE delivery_bookings (
    id UUID PRIMARY KEY,
    society_id UUID NOT NULL REFERENCES societies(id),
    parcel_id UUID NOT NULL REFERENCES parcels(id),
    slot_id UUID NOT NULL REFERENCES delivery_slots(id),
    resident_id UUID NOT NULL REFERENCES user_accounts(id),
    status VARCHAR(24) NOT NULL CHECK (status IN ('CONFIRMED', 'CANCELLED', 'COMPLETED', 'MISSED')),
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cancelled_at TIMESTAMPTZ
);

CREATE INDEX idx_booking_slot_status ON delivery_bookings(slot_id, status);
CREATE INDEX idx_booking_resident_created ON delivery_bookings(resident_id, created_at DESC);
CREATE UNIQUE INDEX uk_active_booking_per_parcel ON delivery_bookings(parcel_id)
    WHERE status = 'CONFIRMED';

CREATE TABLE parcel_custody_events (
    id UUID PRIMARY KEY,
    society_id UUID NOT NULL REFERENCES societies(id),
    parcel_id UUID NOT NULL REFERENCES parcels(id),
    actor_id UUID NOT NULL REFERENCES user_accounts(id),
    event_type VARCHAR(40) NOT NULL,
    details VARCHAR(500),
    occurred_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_custody_parcel_time ON parcel_custody_events(parcel_id, occurred_at);
