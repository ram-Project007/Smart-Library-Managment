package com.smartlibrary.library.Controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartlibrary.library.entity.Reservation;
import com.smartlibrary.library.repository.ReservationRepository;

@RestController
@RequestMapping("/reserve")
public class ReservationController {

    @Autowired
    private ReservationRepository repo;

    @PostMapping("/book")
    public Reservation reserve(
            @RequestParam Long userId,
            @RequestParam Long bookId) {

        Reservation r = new Reservation();

        r.setUserId(userId);
        r.setBookId(bookId);
        r.setReservationDate(LocalDate.now());

        return repo.save(r);
    }

}
