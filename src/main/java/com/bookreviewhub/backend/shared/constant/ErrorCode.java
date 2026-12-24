package com.bookreviewhub.backend.shared.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode {

    // ===== Common Errors =====
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error"),
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "Bad request"),
    UNAUTHORIZED(HttpStatus.UNAUTHORIZED, "Unauthorized"),
    FORBIDDEN(HttpStatus.FORBIDDEN, "Forbidden"),
    NOT_FOUND(HttpStatus.NOT_FOUND, "Resource not found"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "Method not allowed"),
    UNSUPPORTED_MEDIA_TYPE(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Unsupported media type"),

    // ===== Validation =====
    VALIDATION_FAILED(HttpStatus.BAD_REQUEST, "Validation failed"),
    MISSING_REQUEST_PARAMETER(HttpStatus.BAD_REQUEST, "Missing required parameter"),

    // ===== Auth =====
    AUTHENTICATION_FAILED(HttpStatus.UNAUTHORIZED, "Authentication failed"),
    ACCESS_DENIED(HttpStatus.FORBIDDEN, "Access denied"),
    INVALID_TOKEN(HttpStatus.UNAUTHORIZED, "Invalid or expired token"),
    REFRESH_TOKEN_EXPIRED(HttpStatus.UNAUTHORIZED, "Refresh token has expired"),

    // ===== User / Account =====
    USERNAME_ALREADY_EXISTS(HttpStatus.CONFLICT, "Username already exists"),
    EMAIL_ALREADY_EXISTS(HttpStatus.CONFLICT, "Email already exists"),
    USER_NOT_FOUND(HttpStatus.NOT_FOUND, "User not found"),
    INVALID_CREDENTIALS(HttpStatus.UNAUTHORIZED, "Invalid username or password"),
    ACCOUNT_DISABLED(HttpStatus.FORBIDDEN, "Account is disabled"),
    ACCOUNT_LOCKED(HttpStatus.FORBIDDEN, "Account is locked"),

    // ===== Book =====
    BOOK_NOT_FOUND(HttpStatus.NOT_FOUND, "Book not found"),
    BOOK_ALREADY_EXISTS(HttpStatus.CONFLICT, "Book already exists"),

    // ===== Review =====
    REVIEW_NOT_FOUND(HttpStatus.NOT_FOUND, "Review not found"),
    DUPLICATE_REVIEW(HttpStatus.CONFLICT, "You have already reviewed this book"),

    // ===== Upload / Avatar =====
    AVATAR_UPLOAD_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to upload avatar"),
    AVATAR_INVALID_FORMAT(HttpStatus.BAD_REQUEST, "Invalid avatar format"),
    CLOUDINARY_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Error while uploading to Cloudinary"),

    // ===== Token / OAuth2 =====
    OAUTH2_PROVIDER_NOT_SUPPORTED(HttpStatus.BAD_REQUEST, "OAuth2 provider not supported"),
    OAUTH2_PROCESS_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "OAuth2 authentication failed"),

    // ===== Database / System =====
    DATABASE_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "Database error"),
    FILE_STORAGE_FAILED(HttpStatus.INTERNAL_SERVER_ERROR, "Failed to store file");

    private final HttpStatus httpStatus;
    private final String message;
}
