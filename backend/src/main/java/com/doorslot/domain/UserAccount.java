package com.doorslot.domain;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "user_accounts", indexes = {
        @Index(name = "idx_user_society_role", columnList = "society_id, role")
})
public class UserAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(name = "society_id", nullable = false)
    private UUID societyId;
    @Column(name = "apartment_id")
    private UUID apartmentId;
    @Column(name = "full_name", nullable = false, length = 120)
    private String fullName;
    @Column(nullable = false, unique = true, length = 254)
    private String email;
    @Column(name = "password_hash", nullable = false, length = 100)
    private String passwordHash;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private UserRole role;
    @Column(nullable = false)
    private boolean active = true;
    @Column(name = "email_verified", nullable = false)
    private boolean emailVerified = false;
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt = Instant.now();

    protected UserAccount() {}

    public static UserAccount register(UUID societyId, UUID apartmentId, String fullName,
                                       String email, String passwordHash, UserRole role) {
        UserAccount account = new UserAccount();
        account.societyId = societyId;
        account.apartmentId = apartmentId;
        account.fullName = fullName;
        account.email = email;
        account.passwordHash = passwordHash;
        account.role = role;
        return account;
    }

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public UUID getApartmentId() { return apartmentId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public UserRole getRole() { return role; }
    public boolean isActive() { return active; }
    public boolean isEmailVerified() { return emailVerified; }
    public Instant getCreatedAt() { return createdAt; }
}
