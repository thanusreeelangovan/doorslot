package com.doorslot.domain;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "apartments", uniqueConstraints = {
        @UniqueConstraint(name = "uk_apartment_society_unit", columnNames = {"society_id", "unit_number"})
})
public class Apartment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "society_id", nullable = false)
    private UUID societyId;

    @Column(name = "unit_number", nullable = false, length = 24)
    private String unitNumber;

    @Column(name = "block_name", length = 40)
    private String blockName;

    @Column(name = "floor_number")
    private Integer floorNumber;

    protected Apartment() {}

    public UUID getId() { return id; }
    public UUID getSocietyId() { return societyId; }
    public String getUnitNumber() { return unitNumber; }
    public String getBlockName() { return blockName; }
    public Integer getFloorNumber() { return floorNumber; }
}
