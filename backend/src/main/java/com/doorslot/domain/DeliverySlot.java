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

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public Instant getStartsAt() { return startsAt; }
    public Instant getEndsAt() { return endsAt; }
    public int getCapacity() { return capacity; }
    public int getReservedCount() { return reservedCount; }
    public boolean isActive() { return active; }
    public long getVersion() { return version; }
}
