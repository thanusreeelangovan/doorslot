package com.doorslot.repository;

import com.doorslot.domain.DeliverySlot;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface DeliverySlotRepository extends JpaRepository<DeliverySlot, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select slot from DeliverySlot slot where slot.id = :slotId")
    Optional<DeliverySlot> findByIdForUpdate(@Param("slotId") UUID slotId);
}
