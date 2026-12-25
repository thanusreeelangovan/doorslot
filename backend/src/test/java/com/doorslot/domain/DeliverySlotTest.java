package com.doorslot.domain;

import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DeliverySlotTest {
    private static final Instant NOW = Instant.parse("2026-12-26T10:00:00Z");

    @Test
    void reservationIncrementsCountWithoutExceedingCapacity() {
        DeliverySlot slot = DeliverySlot.create(UUID.randomUUID(), NOW.plusSeconds(3600),
                NOW.plusSeconds(7200), 1);

        slot.reserve(NOW);

        assertEquals(1, slot.getReservedCount());
        assertThrows(IllegalStateException.class, () -> slot.reserve(NOW));
        assertEquals(1, slot.getReservedCount());
    }

    @Test
    void releaseReturnsOneUnitOfCapacity() {
        DeliverySlot slot = DeliverySlot.create(UUID.randomUUID(), NOW.plusSeconds(3600),
                NOW.plusSeconds(7200), 2);
        slot.reserve(NOW);
        slot.release();

        assertEquals(0, slot.getReservedCount());
    }

    @Test
    void rejectsInvalidTimeRangeAndCapacity() {
        assertThrows(IllegalArgumentException.class,
                () -> DeliverySlot.create(UUID.randomUUID(), NOW, NOW, 1));
        assertThrows(IllegalArgumentException.class,
                () -> DeliverySlot.create(UUID.randomUUID(), NOW.plusSeconds(1), NOW.plusSeconds(2), 0));
    }

    @Test
    void rejectsSlotsThatHaveAlreadyStarted() {
        DeliverySlot slot = DeliverySlot.create(UUID.randomUUID(), NOW.minusSeconds(1),
                NOW.plusSeconds(3600), 2);

        assertThrows(IllegalStateException.class, () -> slot.reserve(NOW));
    }
}
