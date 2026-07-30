package com.stayhub.roomtype.entity;

import com.stayhub.property.entity.Property;
import com.stayhub.roomtype.enums.RoomCategory;
import com.stayhub.roomtype.enums.SharingType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "room_types")
public class RoomType {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "property_id", nullable = false)
    private Property property;

    @Enumerated(EnumType.STRING)
    private SharingType sharingType;

    @Enumerated(EnumType.STRING)
    private RoomCategory roomCategory;

    @Column(nullable = false)
    private BigDecimal rent;

    @Column(nullable = false)
    private Integer totalBeds;

    @Column(nullable = false)
    private Integer availableBeds;
}