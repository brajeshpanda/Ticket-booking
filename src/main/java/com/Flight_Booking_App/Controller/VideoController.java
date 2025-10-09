package com.Flight_Booking_App.Controller;


import com.Flight_Booking_App.Entity.Video;
import com.Flight_Booking_App.Repository.VideoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/video")
public class VideoController {

    VideoRepository videoRepository;

    public VideoController(VideoRepository videoRepository) {
        this.videoRepository = videoRepository;
    }

    @PostMapping
    public ResponseEntity<Video> createVideo(@RequestBody Video video)
    {
        Video save = videoRepository.save(video);

        return new ResponseEntity<>(save, HttpStatus.CREATED);
    }

    @DeleteMapping
    public void deleteVideo(@RequestParam long id)
    {
        videoRepository.deleteById(id);
    }
}
