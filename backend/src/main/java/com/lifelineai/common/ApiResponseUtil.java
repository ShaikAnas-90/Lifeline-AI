package com.lifelineai.common;

import java.util.List;

import org.springframework.data.domain.Page;

public final class ApiResponseUtil {

    private ApiResponseUtil() {
    }

    public static <T> ApiResponse<T> success(
            String message,
            T data) {

        return new ApiResponse<>(
                true,
                message,
                data
        );
    }

    public static <T> ApiResponse<T> created(
            String message,
            T data) {

        return new ApiResponse<>(
                true,
                message,
                data
        );
    }

    public static <T> ApiResponse<PageResponse<T>> page(
            String message,
            Page<T> page) {

        PageResponse<T> pageResponse = new PageResponse<>(
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast(),
                page.getContent()
        );

        return new ApiResponse<>(
                true,
                message,
                pageResponse
        );
    }

    public static <T> ApiResponse<List<T>> list(
            String message,
            List<T> data) {

        return new ApiResponse<>(
                true,
                message,
                data
        );
    }
}