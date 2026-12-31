package com.netflix.ankitdj;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

import com.netflix.ankitdj.registration.BookingRegistration;
import com.netflix.ankitdj.registration.BookingRegistrationController;
import com.netflix.ankitdj.registration.BookingRegistrationRepository;
import com.netflix.ankitdj.registration.BookingRegistrationRequest;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@SpringBootTest
class AnkitDjApplicationTests {

    @Autowired
    private BookingRegistrationController controller;

    @Autowired
    private BookingRegistrationRepository repository;

    @BeforeEach
    void clearRegistrations() {
        repository.deleteAll();
    }

    @Test
    void contextLoads() {
    }

    @Test
    void registersDjBookingRequest() {
        BookingRegistrationRequest request = new BookingRegistrationRequest(
                "Avery Smith", "avery@example.com", "5551234567", LocalDate.now().plusDays(10),
                "Wedding", "Riverside Hall", 120, "Please bring a wireless microphone."
        );

        ResponseEntity<?> response = controller.register(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        BookingRegistration registration = assertInstanceOf(BookingRegistration.class, response.getBody());
        assertEquals("Avery Smith", registration.getCustomerName());
        assertEquals("PENDING", registration.getStatus());
        assertEquals(1, repository.count());
    }

    @Test
    void rejectsInvalidBookingRequest() {
        BookingRegistrationRequest request = new BookingRegistrationRequest(
                "Avery Smith", "not-an-email", "5551234567", LocalDate.now().plusDays(10),
                "Wedding", "Riverside Hall", 120, null
        );

        ResponseEntity<?> response = controller.register(request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals(0, repository.count());
    }

}
