package com.Flight_Booking_App.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email_id", nullable = false , unique = true)
    private String emailId;

    @Column(name = "mobile", nullable = false, length = 10 , unique = true)
    private String mobile;

    @Column(name = "password", nullable = false)
    private String password;

}