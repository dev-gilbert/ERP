package com.enterprise.erp.contracts;

import java.time.Instant;
import java.util.Map;

public record ApiError(boolean success, ErrorDetail error, Instant timestamp) {
    public record ErrorDetail(String code, String message, Map<String, Object> details) {}
    public static ApiError of(String code, String message) {
        return new ApiError(false, new ErrorDetail(code, message, Map.of()), Instant.now());
    }
}
