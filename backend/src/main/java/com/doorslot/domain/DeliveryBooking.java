package com.doorslot.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "delivery_bookings", indexes = {
        @Index(name = "idx_booking_slot_status", columnList = "slot_id, status"),
        @Index(name = "idx_booking_resident_created", columnList = "resident_id, created_at")
})
public class DeliveryBooking {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "society_id", nullable = false)
    private UUID societyId;
    @Column(name = "parcel_id", nullable = false)
    private UUID parcelId;
    @Column(name = "slot_id", nullable = false)
    private UUID slotId;
    @Column(name = "resident_id", nullable = false)
    private UUID residentId;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 24)
    private BookingStatus status = BookingStatus.CONFIRMED;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();
    @Column(name = "cancelled_at")
    private Instant cancelledAt;

    protected DeliveryBooking() {}

    public static DeliveryBooking confirmed(UUID societyId, UUID parcelId, UUID slotId, UUID residentId) {
        DeliveryBooking booking = new DeliveryBooking();
        booking.societyId = societyId;
        booking.parcelId = parcelId;
        booking.slotId = slotId;
        booking.residentId = residentId;
        return booking;
    }

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public UUID getParcelId() { return parcelId; }
    public UUID getSlotId() { return slotId; }
    public UUID getResidentId() { return residentId; }
    public BookingStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getCancelledAt() { return cancelledAt; }
}
