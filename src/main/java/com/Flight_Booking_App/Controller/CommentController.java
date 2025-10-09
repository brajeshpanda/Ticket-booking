package com.Flight_Booking_App.Controller;


import com.Flight_Booking_App.Entity.Comments;
import com.Flight_Booking_App.Entity.Video;
import com.Flight_Booking_App.Repository.CommentsRepository;
import com.Flight_Booking_App.Repository.VideoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comment")
public class CommentController {


    private CommentsRepository commentsRepository;

    private VideoRepository videoRepository;

    public CommentController(CommentsRepository commentsRepository, VideoRepository videoRepository) {
        this.commentsRepository = commentsRepository;
        this.videoRepository = videoRepository;
    }

    @PostMapping
    public ResponseEntity<Comments> createComment(@RequestBody Comments comments,@RequestParam Long videoId)
    {

        Video video = videoRepository.findById(videoId).get();

        comments.setVideo(video);
         commentsRepository.save(comments);

        return new ResponseEntity<>(comments, HttpStatus.CREATED);
    }


}
