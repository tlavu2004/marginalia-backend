package com.bookreviewhub.backend.shared.dto.response;

import com.bookreviewhub.backend.shared.constant.SuccessCode;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class SuccessResponse<T> {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    private int status;
    private int code;
    private String message;
    private String path;
    private T data;

    public static <T> SuccessResponse<T> of(SuccessCode successCode, String path, T data) {
        return SuccessResponse.<T>builder()
                .timestamp(LocalDateTime.now())
                .status(successCode.getHttpStatus().value())
                .message(successCode.getMessage())
                .path(path)
                .data(data)
                .build();
    }

    public static <T> SuccessResponse<T> ok(SuccessCode code, String path, T data) {
        return of(code, path, data);
    }

    public static <T> SuccessResponse<T> created(SuccessCode code, String path, T data) {
        return of(code, path, data);
    }

    public static SuccessResponse<Void> noContent(SuccessCode code, String path) {
        return of(code, path, null);
    }
}
