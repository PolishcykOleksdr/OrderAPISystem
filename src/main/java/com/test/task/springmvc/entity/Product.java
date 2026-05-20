package com.test.task.springmvc.entity;

import lombok.*;

/**
 * author: user,
 * date: 20.05.2026
 */


@Getter
@Setter
@ToString
@Builder
public class Product {
    private Long id;

    private String name;

    private Double cost;
}