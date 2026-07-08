package com.elearning.exceptions;

public class InvalidReviewerException extends RuntimeException {
    public InvalidReviewerException() {
        super("Reviewer không hợp lệ.");
    }

}
