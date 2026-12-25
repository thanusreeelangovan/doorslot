# DoorSlot data model

## Entity relationship overview

```mermaid
erDiagram
    SOCIETY ||--o{ APARTMENT : contains
    SOCIETY ||--o{ USER_ACCOUNT : has
    APARTMENT ||--o{ USER_ACCOUNT : houses
    SOCIETY ||--o{ PARCEL : receives
    APARTMENT ||--o{ PARCEL : receives
    USER_ACCOUNT ||--o{ PARCEL : registers
    SOCIETY ||--o{ DELIVERY_SLOT : configures
    PARCEL ||--o{ DELIVERY_BOOKING : scheduled_in
    DELIVERY_SLOT ||--o{ DELIVERY_BOOKING : accepts
    USER_ACCOUNT ||--o{ DELIVERY_BOOKING : requests
    PARCEL ||--o{ PARCEL_CUSTODY_EVENT : records
    USER_ACCOUNT ||--o{ PARCEL_CUSTODY_EVENT : performs
```

## Main records

| Entity | Purpose |
|---|---|
| Society | Tenant boundary and society address |
| Apartment | Unit inside a society |
| UserAccount | Resident, society administrator or delivery personnel |
| Parcel | Parcel received for an apartment |
| DeliverySlot | Time window and maximum booking capacity |
| DeliveryBooking | Resident's reservation for a parcel |
| ParcelCustodyEvent | Append-only history of parcel handling events |

## Tenant isolation

Every tenant-owned record carries a `society_id`. Composite foreign keys in the PostgreSQL migration prevent a parcel, apartment, slot, resident or custody actor from being linked across different societies.

Application queries should still scope reads and writes by the authenticated user's society. Database constraints are a second line of defence, not a replacement for authorization.

## Delivery-slot concurrency

A booking transaction obtains a pessimistic write lock on the selected delivery-slot row before checking and incrementing its reserved count. This serializes competing reservations for the same slot. A database check constraint prevents the reserved count from exceeding capacity, and a partial unique index prevents more than one confirmed booking for a parcel.

The service also verifies that the resident belongs to the society and that the parcel belongs to the resident's apartment.

## Parcel lifecycle

Initial statuses:

- `RECEIVED`: society receiving desk has recorded the parcel.
- `READY_FOR_DELIVERY`: parcel can be scheduled for a doorstep handover.
- `OUT_FOR_DELIVERY`: assigned delivery personnel has taken it out.
- `DELIVERED`: handover has been verified.
- `ON_HOLD`: delivery is temporarily blocked.
- `RETURNED`: parcel has been returned to the courier or sender.

Transitions must be enforced in domain services. Do not let controllers write arbitrary status values.
