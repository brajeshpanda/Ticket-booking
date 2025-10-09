package com.Flight_Booking_App.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "comments")
public class Comments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "comments", nullable = false ,length = 5000)
    private String comments;


    @ManyToOne
    @JoinColumn(name = "video_id")
    private Video video;



}