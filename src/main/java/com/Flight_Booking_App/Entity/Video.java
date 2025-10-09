package com.Flight_Booking_App.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "video")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name="Url" , nullable = false , length = 200)
    private String url;


    @OneToMany(mappedBy = "video" , cascade = CascadeType.ALL,orphanRemoval = true)
    private Set<Comments> comments;




}