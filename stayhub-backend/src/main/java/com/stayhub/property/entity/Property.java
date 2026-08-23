package com.stayhub.property.entity;

import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.roomtype.entity.RoomType;
import java.util.List;
import com.stayhub.user.entity.User;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "properties")
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String propertyName;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private String address;

    @Column(nullable = false)
    private String city;

    @Column(nullable = false)
    private String state;

    @Column(nullable = false)
    private String pincode;

    private Boolean wifi;

    private Boolean food;

    private Boolean washingMachine;

    private Boolean tv;

    private Boolean locker;

    private Boolean parking;

    private Boolean security;

    private Boolean water24Hours;

    @OneToMany(mappedBy = "property", cascade = CascadeType.ALL)
    private List<RoomType> roomTypes;

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @Enumerated(EnumType.STRING)
    private PropertyStatus status;

}
