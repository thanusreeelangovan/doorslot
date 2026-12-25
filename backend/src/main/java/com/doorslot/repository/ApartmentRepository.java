package com.doorslot.repository;

import com.doorslot.domain.Apartment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApartmentRepository extends JpaRepository<Apartment, UUID> {
    List<Apartment> findAllBySocietyIdOrderByUnitNumber(UUID societyId);
}
