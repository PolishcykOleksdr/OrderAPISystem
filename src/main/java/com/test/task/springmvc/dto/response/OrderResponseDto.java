package com.test.task.springmvc.dto.response;

import java.time.LocalDate;
import java.util.List;

/**
 * author: user,
 * date: 20.05.2026
 */

public record OrderResponseDto(
        Long id,
        LocalDate creationDate,
        Double totalCost,
        List<ProductResponseDto> productList
) {
}