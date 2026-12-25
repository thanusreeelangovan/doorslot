package com.doorslot.service;

import com.doorslot.domain.*;
import com.doorslot.repository.DeliveryBookingRepository;
import com.doorslot.repository.DeliverySlotRepository;
import com.doorslot.repository.ParcelRepository;
import com.doorslot.repository.UserAccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeliveryBookingServiceTest {
    private static final Instant NOW = Instant.parse("2026-12-26T10:00:00Z");

    @Mock private DeliverySlotRepository slotRepository;
    @Mock private ParcelRepository parcelRepository;
    @Mock private UserAccountRepository userRepository;
    @Mock private DeliveryBookingRepository bookingRepository;

    private DeliveryBookingService service;
    private UUID societyId;
    private UUID residentId;
    private UUID apartmentId;
    private UUID parcelId;
    private UUID slotId;

    @BeforeEach
    void setUp() {
        service = new DeliveryBookingService(slotRepository, parcelRepository, userRepository,
                bookingRepository, Clock.fixed(NOW, ZoneOffset.UTC));
        societyId = UUID.randomUUID();
        residentId = UUID.randomUUID();
        apartmentId = UUID.randomUUID();
        parcelId = UUID.randomUUID();
        slotId = UUID.randomUUID();
    }

    @Test
    void booksParcelForResidentAndReservesOneSlotCapacity() {
        UserAccount resident = UserAccount.register(societyId, apartmentId, "Resident",
                "resident@example.test", "hashed-password", UserRole.RESIDENT);
        Parcel parcel = Parcel.register(societyId, apartmentId, "TRACK-100", "Courier",
                "Sender", "Resident", UUID.randomUUID(), null);
        DeliverySlot slot = DeliverySlot.create(societyId, NOW.plusSeconds(3600),
                NOW.plusSeconds(7200), 3);

        when(userRepository.findByIdAndSocietyIdAndRole(residentId, societyId, UserRole.RESIDENT))
                .thenReturn(Optional.of(resident));
        when(parcelRepository.findByIdAndSocietyId(parcelId, societyId)).thenReturn(Optional.of(parcel));
        when(bookingRepository.existsByParcelIdAndStatus(parcelId, BookingStatus.CONFIRMED)).thenReturn(false);
        when(slotRepository.findByIdForUpdate(slotId)).thenReturn(Optional.of(slot));
        when(bookingRepository.save(any(DeliveryBooking.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        DeliveryBooking booking = service.book(societyId, residentId, parcelId, slotId);

        assertEquals(societyId, booking.getSocietyId());
        assertEquals(parcelId, booking.getParcelId());
        assertEquals(slotId, booking.getSlotId());
        assertEquals(residentId, booking.getResidentId());
        assertEquals(ParcelStatus.READY_FOR_DELIVERY, parcel.getStatus());
        assertEquals(1, slot.getReservedCount());
        verify(parcelRepository).save(parcel);
        verify(bookingRepository).save(any(DeliveryBooking.class));
    }

    @Test
    void residentCannotBookParcelBelongingToAnotherApartment() {
        UserAccount resident = UserAccount.register(societyId, UUID.randomUUID(), "Resident",
                "resident@example.test", "hashed-password", UserRole.RESIDENT);
        Parcel parcel = Parcel.register(societyId, apartmentId, "TRACK-101", "Courier",
                "Sender", "Other resident", UUID.randomUUID(), null);

        when(userRepository.findByIdAndSocietyIdAndRole(residentId, societyId, UserRole.RESIDENT))
                .thenReturn(Optional.of(resident));
        when(parcelRepository.findByIdAndSocietyId(parcelId, societyId)).thenReturn(Optional.of(parcel));

        assertThrows(IllegalArgumentException.class,
                () -> service.book(societyId, residentId, parcelId, slotId));
        verifyNoInteractions(slotRepository);
        verify(bookingRepository, never()).save(any());
    }

    @Test
    void rejectsBookingWhenSlotIsFull() {
        UserAccount resident = UserAccount.register(societyId, apartmentId, "Resident",
                "resident@example.test", "hashed-password", UserRole.RESIDENT);
        Parcel parcel = Parcel.register(societyId, apartmentId, "TRACK-102", "Courier",
                "Sender", "Resident", UUID.randomUUID(), null);
        DeliverySlot slot = DeliverySlot.create(societyId, NOW.plusSeconds(3600),
                NOW.plusSeconds(7200), 1);
        slot.reserve(NOW);

        when(userRepository.findByIdAndSocietyIdAndRole(residentId, societyId, UserRole.RESIDENT))
                .thenReturn(Optional.of(resident));
        when(parcelRepository.findByIdAndSocietyId(parcelId, societyId)).thenReturn(Optional.of(parcel));
        when(bookingRepository.existsByParcelIdAndStatus(parcelId, BookingStatus.CONFIRMED)).thenReturn(false);
        when(slotRepository.findByIdForUpdate(slotId)).thenReturn(Optional.of(slot));

        assertThrows(IllegalStateException.class,
                () -> service.book(societyId, residentId, parcelId, slotId));
        verify(bookingRepository, never()).save(any());
    }
}
