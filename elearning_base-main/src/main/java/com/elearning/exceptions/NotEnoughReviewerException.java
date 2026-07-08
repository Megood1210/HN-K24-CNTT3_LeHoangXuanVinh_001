package com.elearning.exceptions;

public class NotEnoughReviewerException extends RuntimeException {
    public NotEnoughReviewerException() {
        super("Không đủ học viên để phân công Reviewer.");
    }

}
