package com.doorslot.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "parcel_custody_events", indexes = {
        @Index(name = "idx_custody_parcel_time", columnList = "parcel_id, occurred_at")
})
public class ParcelCustodyEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "society_id", nullable = false)
    private UUID societyId;

    @Column(name = "parcel_id", nullable = false)
    private UUID parcelId;

    @Column(name = "actor_id", nullable = false)
    private UUID actorId;

    @Column(name = "event_type", nullable = false, length = 40)
    private String eventType;

    @Column(name = "details", length = 500)
    private String details;

    @Column(name = "occurred_at", nullable = false, updatable = false)
    private Instant occurredAt = Instant.now();

    protected ParcelCustodyEvent() {}

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public UUID getParcelId() { return parcelId; }
    public UUID getActorId() { return actorId; }
    public String getEventType() { return eventType; }
    public String getDetails() { return details; }
    public Instant getOccurredAt() { return occurredAt; }
}
