package com.elearning.models.repositories;

import com.elearning.models.entities.PeerReview;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeerReviewRepository extends JpaRepository<PeerReview,Long> {
    List<PeerReview> findBySubmissionId(Long submissionId);

}
