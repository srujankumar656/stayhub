package com.stayhub.property.specification;

import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import org.springframework.data.jpa.domain.Specification;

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
}