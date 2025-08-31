package com.bookreviewhub.backend.shared.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum SuccessCode {

    // ===== Common =====
    OK(HttpStatus.OK, "Request processed successfully"),
    CREATED(HttpStatus.CREATED, "Resource created successfully"),
    NO_CONTENT(HttpStatus.NO_CONTENT, "No content"),

    // ===== Auth =====
    REGISTER_SUCCESS(HttpStatus.CREATED, "User registered successfully"),
    LOGIN_SUCCESS(HttpStatus.OK, "Login successful"),
    LOGOUT_SUCCESS(HttpStatus.OK, "Logout successful"),

    // ===== Account =====
    ACCOUNT_UPDATED(HttpStatus.OK, "Account updated successfully"),
    ACCOUNT_DELETED(HttpStatus.OK, "Account deleted successfully"),

    // ===== Book =====
    BOOK_CREATED(HttpStatus.CREATED, "Book added successfully"),
    BOOK_UPDATED(HttpStatus.OK, "Book updated successfully"),
    BOOK_DELETED(HttpStatus.OK, "Book deleted successfully"),

    // ===== Review =====
    REVIEW_SUBMITTED(HttpStatus.CREATED, "Review submitted successfully"),
    REVIEW_UPDATED(HttpStatus.OK, "Review updated successfully"),
    REVIEW_DELETED(HttpStatus.OK, "Review deleted successfully"),

    // ===== Avatar / Upload =====
    AVATAR_UPLOADED(HttpStatus.CREATED, "Avatar uploaded successfully"),
    AVATAR_REMOVED(HttpStatus.OK, "Avatar removed successfully"),

    // ===== Token =====
    TOKEN_REFRESHED(HttpStatus.OK, "Token refreshed successfully");

    private final HttpStatus httpStatus;
    private final String message;
}
