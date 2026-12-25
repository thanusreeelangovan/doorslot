package com.doorslot.repository;

import com.doorslot.domain.Society;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SocietyRepository extends JpaRepository<Society, UUID> {
    Optional<Society> findBySocietyCode(String societyCode);
}
