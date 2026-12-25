package com.doorslot.repository;

import com.doorslot.domain.Parcel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ParcelRepository extends JpaRepository<Parcel, UUID> {
    List<Parcel> findAllBySocietyIdAndApartmentIdOrderByReceivedAtDesc(UUID societyId, UUID apartmentId);
    List<Parcel> findAllBySocietyIdAndStatusOrderByReceivedAtDesc(UUID societyId, com.doorslot.domain.ParcelStatus status);
}
