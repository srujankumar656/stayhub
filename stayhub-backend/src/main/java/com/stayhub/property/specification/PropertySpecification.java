package com.stayhub.property.specification;

import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import com.stayhub.roomtype.entity.RoomType;
import com.stayhub.roomtype.enums.SharingType;
import com.stayhub.roomtype.enums.RoomCategory;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Join;
import java.math.BigDecimal;

public class PropertySpecification {

    public static Specification<Property> hasCity(String city) {
        return (root, query, criteriaBuilder) ->
                city == null || city.isBlank()
                        ? null
                        : criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("city")),
                        city.toLowerCase()
                );
    }

    public static Specification<Property> hasState(String state) {
        return (root, query, criteriaBuilder) ->
                state == null || state.isBlank()
                        ? null
                        : criteriaBuilder.equal(
                        criteriaBuilder.lower(root.get("state")),
                        state.toLowerCase()
                );
    }

    public static Specification<Property> hasStatus(PropertyStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null
                        ? null
                        : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Property> hasMinRent(BigDecimal minRent) {
        return (root, query, criteriaBuilder) -> {

            if (minRent == null) {
                return null;
            }

            Join<Property, RoomType> roomTypeJoin =
                    root.join("roomTypes");

            return criteriaBuilder.greaterThanOrEqualTo(
                    roomTypeJoin.get("rent"),
                    minRent
            );
        };
    }

    public static Specification<Property> hasMaxRent(BigDecimal maxRent) {
        return (root, query, criteriaBuilder) -> {

            if (maxRent == null) {
                return null;
            }

            Join<Property, RoomType> roomTypeJoin =
                    root.join("roomTypes");

            return criteriaBuilder.lessThanOrEqualTo(
                    roomTypeJoin.get("rent"),
                    maxRent
            );
        };
    }

    public static Specification<Property> hasSharingType(SharingType sharingType) {
        return (root, query, criteriaBuilder) -> {

            if (sharingType == null) {
                return null;
            }

            Join<Property, RoomType> roomTypeJoin =
                    root.join("roomTypes");

            return criteriaBuilder.equal(
                    roomTypeJoin.get("sharingType"),
                    sharingType
            );
        };
    }

    public static Specification<Property> hasRoomCategory(RoomCategory roomCategory) {
        return (root, query, criteriaBuilder) -> {

            if (roomCategory == null) {
                return null;
            }

            Join<Property, RoomType> roomTypeJoin =
                    root.join("roomTypes");

            return criteriaBuilder.equal(
                    roomTypeJoin.get("roomCategory"),
                    roomCategory
            );
        };
    }
}