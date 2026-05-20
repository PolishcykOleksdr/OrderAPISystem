package com.test.task.springmvc.dto.request;

/**
 * author: user,
 * date: 20.05.2026
 */
public record ProductRequestDto(
        Long id,
        String name,
        Double cost
) {
}
