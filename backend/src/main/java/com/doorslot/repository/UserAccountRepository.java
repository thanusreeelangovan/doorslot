package com.doorslot.repository;

import com.doorslot.domain.UserAccount;
import com.doorslot.domain.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository extends JpaRepository<UserAccount, UUID> {
    Optional<UserAccount> findByEmailIgnoreCase(String email);
    boolean existsByEmailIgnoreCase(String email);
    Optional<UserAccount> findByIdAndSocietyIdAndRole(UUID id, UUID societyId, UserRole role);
}
