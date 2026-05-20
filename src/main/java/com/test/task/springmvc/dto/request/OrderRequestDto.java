package com.test.task.springmvc.dto.request;


import java.util.List;

/**
 * author: user,
 * date: 20.05.2026
 */

public record OrderRequestDto(
        List<ProductRequestDto> productList
) {
}
