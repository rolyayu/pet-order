package org.rolyayu.orderservice.controllers;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.rolyayu.orderservice.base.annotations.CurrentUserEmail;
import org.rolyayu.orderservice.domain.Order;
import org.rolyayu.orderservice.dto.AlterOrderDto;
import org.rolyayu.orderservice.mapper.OrderMapper;
import org.rolyayu.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
@PreAuthorize("hasRole('CUSTOMER')")
public class OrderController {

    private final OrderMapper mapper;

    private final OrderService service;

    @GetMapping
    public List<Order> findAllByUser(@CurrentUserEmail String email) {
        return service.findOrdersByEmail(email);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String sendOrder(@RequestBody AlterOrderDto dto, @CurrentUserEmail String email) {
        Order order = mapper.mapAlterDtoToOrder(dto);
        order.setUserEmail(email);
        return service.saveOrder(order);
    }

    @PutMapping("/order/{id}")
    public Order updateOrder(@PathVariable("id") String orderId,
                             @RequestBody AlterOrderDto dto,
                             @CurrentUserEmail String email) {
        Order order = mapper.mapAlterDtoToOrder(dto);
        order.setId(orderId);
        order.setUserEmail(email);
        return service.updateOrder(order);
    }
}
