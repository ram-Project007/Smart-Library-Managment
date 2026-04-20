package com.smartlibrary.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.smartlibrary.library.entity.Reservation;


public interface ReservationRepository extends JpaRepository<Reservation,Long>{
        List<Reservation> findByBookIdOrderByReservationDate(Long bookId);
}