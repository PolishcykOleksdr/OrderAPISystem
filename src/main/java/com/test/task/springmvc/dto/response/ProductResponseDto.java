package com.test.task.springmvc.dto.response;

/**
 * author: user,
 * date: 20.05.2026
 */
public record ProductResponseDto(
        Long id,
        String name,
        Double cost
) {
}
