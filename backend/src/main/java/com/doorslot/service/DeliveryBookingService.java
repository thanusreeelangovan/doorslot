package com.doorslot.service;

import com.doorslot.domain.*;
import com.doorslot.repository.DeliveryBookingRepository;
import com.doorslot.repository.DeliverySlotRepository;
import com.doorslot.repository.ParcelRepository;
import com.doorslot.repository.UserAccountRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.util.UUID;

@Service
public class DeliveryBookingService {
    private final DeliverySlotRepository slotRepository;
    private final ParcelRepository parcelRepository;
    private final UserAccountRepository userRepository;
    private final DeliveryBookingRepository bookingRepository;
    private final Clock clock;

    public DeliveryBookingService(DeliverySlotRepository slotRepository,
                                  ParcelRepository parcelRepository,
                                  UserAccountRepository userRepository,
                                  DeliveryBookingRepository bookingRepository,
                                  Clock clock) {
        this.slotRepository = slotRepository;
        this.parcelRepository = parcelRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.clock = clock;
    }

    @Transactional
    public DeliveryBooking book(UUID societyId, UUID residentId, UUID parcelId, UUID slotId) {
        UserAccount resident = userRepository
                .findByIdAndSocietyIdAndRole(residentId, societyId, UserRole.RESIDENT)
                .orElseThrow(() -> new IllegalArgumentException("Resident was not found in this society"));

        if (!resident.isActive() || resident.getApartmentId() == null) {
            throw new IllegalStateException("Resident account is not eligible to book deliveries");
        }

        Parcel parcel = parcelRepository.findByIdAndSocietyId(parcelId, societyId)
                .orElseThrow(() -> new IllegalArgumentException("Parcel was not found in this society"));

        if (!parcel.getApartmentId().equals(resident.getApartmentId())) {
            throw new IllegalArgumentException("Resident cannot book another apartment's parcel");
        }

        if (bookingRepository.existsByParcelIdAndStatus(parcelId, BookingStatus.CONFIRMED)) {
            throw new IllegalStateException("Parcel already has an active delivery booking");
        }

        DeliverySlot slot = slotRepository.findByIdForUpdate(slotId)
                .orElseThrow(() -> new IllegalArgumentException("Delivery slot was not found"));

        if (!slot.getSocietyId().equals(societyId)) {
            throw new IllegalArgumentException("Delivery slot does not belong to this society");
        }

        parcel.prepareForDelivery();
        slot.reserve(clock.instant());
        parcelRepository.save(parcel);

        DeliveryBooking booking = DeliveryBooking.confirmed(societyId, parcelId, slotId, residentId);
        return bookingRepository.save(booking);
    }
}
