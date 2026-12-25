package com.doorslot.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "delivery_slots", indexes = {
        @Index(name = "idx_slot_society_start", columnList = "society_id, starts_at")
})
public class DeliverySlot {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "society_id", nullable = false)
    private UUID societyId;
    @Column(name = "starts_at", nullable = false)
    private Instant startsAt;
    @Column(name = "ends_at", nullable = false)
    private Instant endsAt;
    @Column(nullable = false)
    private int capacity;
    @Column(name = "reserved_count", nullable = false)
    private int reservedCount = 0;
    @Column(nullable = false)
    private boolean active = true;
    @Version
    private long version;

    protected DeliverySlot() {}

    public static DeliverySlot create(UUID societyId, Instant startsAt, Instant endsAt, int capacity) {
        if (startsAt == null || endsAt == null || !endsAt.isAfter(startsAt)) {
            throw new IllegalArgumentException("Delivery slot must have a valid time range");
        }
        if (capacity < 1) {
            throw new IllegalArgumentException("Delivery slot capacity must be positive");
        }
        DeliverySlot slot = new DeliverySlot();
        slot.societyId = societyId;
        slot.startsAt = startsAt;
        slot.endsAt = endsAt;
        slot.capacity = capacity;
        return slot;
    }

    public void reserve(Instant now) {
        if (!active) throw new IllegalStateException("Delivery slot is inactive");
        if (!startsAt.isAfter(now)) throw new IllegalStateException("Delivery slot has already started");
        if (reservedCount >= capacity) throw new IllegalStateException("Delivery slot is full");
        reservedCount++;
    }

    public void release() {
        if (reservedCount <= 0) throw new IllegalStateException("Delivery slot has no reservations to release");
        reservedCount--;
    }

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public Instant getStartsAt() { return startsAt; }
    public Instant getEndsAt() { return endsAt; }
    public int getCapacity() { return capacity; }
    public int getReservedCount() { return reservedCount; }
    public boolean isActive() { return active; }
    public long getVersion() { return version; }
}
