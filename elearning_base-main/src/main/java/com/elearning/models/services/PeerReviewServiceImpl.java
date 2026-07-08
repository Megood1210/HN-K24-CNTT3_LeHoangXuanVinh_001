package com.elearning.models.services;

import com.elearning.exceptions.InvalidReviewerException;
import com.elearning.exceptions.NotEnoughReviewerException;
import com.elearning.models.entities.*;
import com.elearning.models.repositories.AssignmentRepository;
import com.elearning.models.repositories.PeerReviewRepository;
import com.elearning.models.repositories.SubmissionRepository;
import com.elearning.models.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class PeerReviewServiceImpl implements PeerReviewService {

    private final UserRepository userRepository;
    private final AssignmentRepository assignmentRepository;
    private final SubmissionRepository submissionRepository;
    private final PeerReviewRepository peerReviewRepository;

    @Override
    public Submission submitAssignment(Long userId,
                                       Long assignmentId,
                                       String content) {

        log.info("Student {} submit assignment {}", userId, assignmentId);

        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        Submission submission = new Submission();
        submission.setOwner(owner);
        submission.setAssignment(assignment);
        submission.setContent(content);
        submission.setStatus(SubmissionStatus.PENDING);

        submission = submissionRepository.save(submission);

        List<User> reviewers = new ArrayList<>(
                userRepository.findAll()
                        .stream()
                        .filter(u -> "STUDENT".equalsIgnoreCase(u.getRole()))
                        .toList()
        );

        reviewers.removeIf(u -> u.getId().equals(userId));

        if (reviewers.size() < 2) {
            throw new NotEnoughReviewerException();
        }

        Collections.shuffle(reviewers);

        for (int i = 0; i < 2; i++) {

            PeerReview review = new PeerReview();

            review.setSubmission(submission);
            review.setReviewer(reviewers.get(i));
            review.setStatus(ReviewStatus.WAITING);

            peerReviewRepository.save(review);
        }

        log.info("Submission {} assigned to 2 reviewers", submission.getId());

        return submission;
    }

    @Override
    public void gradePeerReview(Long reviewerId,
                                Long reviewId,
                                double score) {

        log.info("Reviewer {} grading review {}", reviewerId, reviewId);

        PeerReview review = peerReviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

        if (!review.getReviewer().getId().equals(reviewerId)) {
            throw new InvalidReviewerException();
        }

        review.setScore(score);
        review.setStatus(ReviewStatus.DONE);

        peerReviewRepository.save(review);

        List<PeerReview> reviews =
                peerReviewRepository.findBySubmissionId(
                        review.getSubmission().getId());

        boolean allCompleted = reviews.stream()
                .allMatch(r -> r.getStatus() == ReviewStatus.DONE);

        if (allCompleted) {

            double average = reviews.stream()
                    .filter(r -> r.getScore() != null)
                    .mapToDouble(PeerReview::getScore)
                    .average()
                    .orElse(0);

            Submission submission = review.getSubmission();

            submission.setScore(average);
            submission.setStatus(SubmissionStatus.COMPLETED);

            submissionRepository.save(submission);

            log.info("Submission {} completed. Average score = {}",
                    submission.getId(), average);
        }
    }
}