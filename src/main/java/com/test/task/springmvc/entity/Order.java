package com.test.task.springmvc.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.util.List;

/**
 * author: user,
 * date: 20.05.2026
 */

@Getter
@Setter
@ToString
@Builder
public class Order {
    private Long id;

    private LocalDate creationDate;

    private Double totalCost;

    private List<Product> productList;
}