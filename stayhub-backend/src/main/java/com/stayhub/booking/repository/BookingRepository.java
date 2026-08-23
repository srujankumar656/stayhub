package com.stayhub.booking.repository;

import com.stayhub.booking.entity.Booking;
import com.stayhub.booking.enums.BookingStatus;
import com.stayhub.user.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByTenant(User tenant);

    List<Booking> findByStatus(BookingStatus status);

    List<Booking> findByRoomTypeId(Long roomTypeId);

    List<Booking> findByRoomTypePropertyOwnerIdAndStatus(
            Long ownerId,
            BookingStatus status
    );
}