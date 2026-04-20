package com.smartlibrary.library.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.smartlibrary.library.entity.Reservation;
import com.smartlibrary.library.repository.ReservationRepository;

@Service
public class ReservationService {

    @Autowired
    ReservationRepository repo;

    public Reservation reserve(Long bookId, Long userId) {

        Reservation r = new Reservation();
        r.setBookId(bookId);
        r.setUserId(userId);
        r.setReservationDate(LocalDate.now());
        r.setStatus("WAITING");

        return repo.save(r);
    }}