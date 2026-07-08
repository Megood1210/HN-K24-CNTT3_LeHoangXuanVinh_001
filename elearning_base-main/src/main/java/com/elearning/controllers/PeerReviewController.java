package com.elearning.controllers;

import com.elearning.models.entities.Submission;
import com.elearning.models.services.PeerReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/peer-review")
public class PeerReviewController {
    @Autowired
    private PeerReviewService service;

    @PostMapping("/submit")
    public Submission submit(

            @RequestParam Long userId,
            @RequestParam Long assignmentId,
            @RequestBody String content){

        return service.submitAssignment(
                userId,
                assignmentId,
                content);

    }

    @PostMapping("/grade")
    public String grade(

            @RequestParam Long reviewerId,
            @RequestParam Long reviewId,
            @RequestParam double score){

        service.gradePeerReview(
                reviewerId,
                reviewId,
                score);

        return "Review submitted successfully";
    }

}