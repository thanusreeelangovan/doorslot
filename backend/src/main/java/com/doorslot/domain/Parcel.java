package com.doorslot.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "parcels", indexes = {
        @Index(name = "idx_parcel_society_status", columnList = "society_id, status"),
        @Index(name = "idx_parcel_apartment_received", columnList = "apartment_id, received_at")
})
public class Parcel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "society_id", nullable = false)
    private UUID societyId;
    @Column(name = "apartment_id", nullable = false)
    private UUID apartmentId;
    @Column(name = "tracking_reference", length = 100)
    private String trackingReference;
    @Column(name = "courier_name", nullable = false, length = 100)
    private String courierName;
    @Column(name = "sender_name", length = 120)
    private String senderName;
    @Column(name = "recipient_name", nullable = false, length = 120)
    private String recipientName;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private ParcelStatus status = ParcelStatus.RECEIVED;
    @Column(name = "received_at", nullable = false)
    private Instant receivedAt = Instant.now();
    @Column(name = "registered_by", nullable = false)
    private UUID registeredBy;
    @Column(length = 500)
    private String notes;

    protected Parcel() {}

    public static Parcel register(UUID societyId, UUID apartmentId, String trackingReference,
                                  String courierName, String senderName, String recipientName,
                                  UUID registeredBy, String notes) {
        Parcel parcel = new Parcel();
        parcel.societyId = societyId;
        parcel.apartmentId = apartmentId;
        parcel.trackingReference = trackingReference;
        parcel.courierName = courierName;
        parcel.senderName = senderName;
        parcel.recipientName = recipientName;
        parcel.registeredBy = registeredBy;
        parcel.notes = notes;
        return parcel;
    }

    public void prepareForDelivery() {
        if (status != ParcelStatus.RECEIVED && status != ParcelStatus.READY_FOR_DELIVERY) {
            throw new IllegalStateException("Parcel is not eligible for delivery scheduling");
        }
        status = ParcelStatus.READY_FOR_DELIVERY;
    }

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public UUID getApartmentId() { return apartmentId; }
    public String getTrackingReference() { return trackingReference; }
    public String getCourierName() { return courierName; }
    public String getSenderName() { return senderName; }
    public String getRecipientName() { return recipientName; }
    public ParcelStatus getStatus() { return status; }
    public Instant getReceivedAt() { return receivedAt; }
    public UUID getRegisteredBy() { return registeredBy; }
    public String getNotes() { return notes; }
}
