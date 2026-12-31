
package com.netflix.ankitdj.controller;

import com.netflix.ankitdj.entity.Booking;
import com.netflix.ankitdj.repository.BookingRepo;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Api/contro")
@RequiredArgsConstructor
public class BookingController {

    private final BookingRepo bookingRepo;

    @PostMapping("/registerDj")
    public ResponseEntity<?> registerDj(
            @RequestBody Booking booking) {

        try {

            Booking savedBooking = bookingRepo.save(booking);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedBooking);

        } catch (Exception e) {

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Booking failed. Please try again.");

        }
    }
}
