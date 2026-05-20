package com.test.task.springmvc.repository;

import com.test.task.springmvc.dto.request.OrderRequestDto;
import com.test.task.springmvc.dto.request.ProductRequestDto;
import com.test.task.springmvc.entity.Order;
import com.test.task.springmvc.entity.Product;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * author: user,
 * date: 20.05.2026
 */

@Repository
public class OrderRepository {
    private final List<Order> orderList = new ArrayList<>();
    private long counter = 1;

    public Order getById(Long id){
        return orderList.stream()
                .filter(order -> Objects.equals(order.getId(), id))
                .findFirst()
                .orElse(null);
    }

    public List<Order> getAllOrders(){
        return orderList;
    }

    public Long addOrder(List<ProductRequestDto> productList){
        Order order = Order.builder()
                .id(counter++)
                .creationDate(LocalDate.now())
                .totalCost(
                        productList.stream()
                                .mapToDouble(ProductRequestDto::cost).sum()
                )
                .productList(
                        productList.stream().map(prd ->
                                Product.builder().id(prd.id())
                                        .name(prd.name())
                                        .cost(prd.cost())
                                        .build()
                        ).toList()
                )
                .build();

        orderList.add(order);

        return order.getId();
    }
}