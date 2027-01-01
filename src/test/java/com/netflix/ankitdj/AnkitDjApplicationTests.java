package com.netflix.ankitdj;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.netflix.ankitdj.controller.BookingController;
import com.netflix.ankitdj.entity.Booking;
import com.netflix.ankitdj.repository.BookingRepo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:ankitdjtest;DB_CLOSE_DELAY=-1;MODE=MySQL",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.hibernate.ddl-auto=create-drop"
})
class AnkitDjApplicationTests {

    @Autowired
    private BookingController controller;

    @Autowired
    private BookingRepo repository;

    @BeforeEach
    void clearRegistrations() {
        repository.deleteAll();
    }

    @Test
    void contextLoads() {
    }

    @Test
    void registersDjBookingRequest() {
        Booking booking = new Booking();
        booking.setName("Avery Smith");
        booking.setVillage("Sarsawa Chhawdi");
        booking.setCity("Sarsawa");
        booking.setPhoneNumber("5551234567");

        ResponseEntity<?> response = controller.registerDj(booking);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        Booking savedBooking = assertInstanceOf(Booking.class, response.getBody());
        assertEquals("Avery Smith", savedBooking.getName());
        assertEquals(1, repository.count());
    }

    @Test
    void persistsBookingDetails() {
        Booking booking = new Booking();
        booking.setName("Avery Smith");
        booking.setPhoneNumber("5551234567");

        Booking savedBooking = repository.save(booking);

        assertEquals(1, repository.count());
        assertEquals("5551234567", repository.findById(savedBooking.getId()).orElseThrow().getPhoneNumber());
    }

}
