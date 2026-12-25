package com.doorslot.repository;

import com.doorslot.domain.DeliveryBooking;
import com.doorslot.domain.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DeliveryBookingRepository extends JpaRepository<DeliveryBooking, UUID> {
    List<DeliveryBooking> findAllBySocietyIdAndResidentIdOrderByCreatedAtDesc(UUID societyId, UUID residentId);
    List<DeliveryBooking> findAllBySlotIdAndStatus(UUID slotId, BookingStatus status);
    boolean existsByParcelIdAndStatus(UUID parcelId, BookingStatus status);
}
