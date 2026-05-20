package com.test.task.springmvc.service;

import com.test.task.springmvc.dto.request.OrderRequestDto;
import com.test.task.springmvc.dto.response.OrderResponseDto;
import com.test.task.springmvc.dto.response.ProductResponseDto;
import com.test.task.springmvc.entity.Order;
import com.test.task.springmvc.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * author: user,
 * date: 20.05.2026
 */

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository repository;

    public OrderResponseDto getOrderById(Long id){
        Order entity = repository.getById(id);

        if(entity == null){
            return null;
        }

        return new OrderResponseDto(
                id,
                entity.getCreationDate(),
                entity.getTotalCost(),
                entity.getProductList()
                        .stream()
                        .map(p -> new ProductResponseDto(p.getId(), p.getName(), p.getCost())).toList()
        );
    }

    public List<OrderResponseDto> getAllOrders() {
        List<Order> orders = repository.getAllOrders();

        return orders.stream().map(o ->
                new OrderResponseDto(
                        o.getId(),
                        o.getCreationDate(),
                        o.getTotalCost(),
                        o.getProductList().stream()
                                .map(p -> new ProductResponseDto(p.getId(), p.getName(), p.getCost())).toList()
                )).toList();
    }

    public Long createOrder(OrderRequestDto orderRequestDto) {
        return repository.addOrder(orderRequestDto.productList());
    }
}