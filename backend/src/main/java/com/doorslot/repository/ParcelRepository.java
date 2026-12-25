package com.doorslot.repository;

import com.doorslot.domain.Parcel;
import com.doorslot.domain.ParcelStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ParcelRepository extends JpaRepository<Parcel, UUID> {
    Optional<Parcel> findByIdAndSocietyId(UUID id, UUID societyId);
    List<Parcel> findAllBySocietyIdAndApartmentIdOrderByReceivedAtDesc(UUID societyId, UUID apartmentId);
    List<Parcel> findAllBySocietyIdAndStatusOrderByReceivedAtDesc(UUID societyId, ParcelStatus status);
}
