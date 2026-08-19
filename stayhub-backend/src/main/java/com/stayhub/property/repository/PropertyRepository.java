package com.stayhub.property.repository;

import com.stayhub.property.entity.Property;
import com.stayhub.property.enums.PropertyStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PropertyRepository extends JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {

    List<Property> findByStatus(PropertyStatus status);

    List<Property> findByStatusAndCityIgnoreCase(
            PropertyStatus status,
            String city
    );

    List<Property> findByStatusAndStateIgnoreCase(
            PropertyStatus status,
            String state
    );
}
