
package com.netflix.ankitdj.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String village;

    private String city;

    private String phoneNumber;       // Mandatory

    private String alternatePhone;   // Optional

    private LocalDate mandhaDate;

    private LocalDate baratDate;
}
