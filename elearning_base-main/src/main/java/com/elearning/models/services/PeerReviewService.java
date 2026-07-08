package com.elearning.models.services;

import com.elearning.models.entities.Submission;

public interface PeerReviewService {
    Submission submitAssignment(
            Long userId,
            Long assignmentId,
            String content);

    void gradePeerReview(
            Long reviewerId,
            Long reviewId,
            double score);

}
