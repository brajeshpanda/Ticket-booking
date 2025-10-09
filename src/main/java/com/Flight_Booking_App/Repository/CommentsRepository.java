package com.Flight_Booking_App.Repository;

import com.Flight_Booking_App.Entity.Comments;
import com.Flight_Booking_App.Entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentsRepository extends JpaRepository<Comments, Long> {

    List<Comments> findByVideo(Video video);

}
