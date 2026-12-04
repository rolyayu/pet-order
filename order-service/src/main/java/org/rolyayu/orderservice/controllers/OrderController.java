package org.rolyayu.orderservice.controllers;

import lombok.RequiredArgsConstructor;
import org.rolyayu.orderservice.domain.Order;
import org.rolyayu.orderservice.dto.AlterOrderDto;
import org.rolyayu.orderservice.mapper.OrderMapper;
import org.rolyayu.orderservice.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderMapper mapper;

    private final OrderService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    //TODO get Email from requesting users
    public String sendOrder(@RequestBody AlterOrderDto dto) {
        String email = "ranton497@gmail.com";
        Order order = mapper.mapAlterDtoToOrder(dto);
        order.setUserEmail(email);
        return service.saveOrder(order);
    }

    @PutMapping("/order/{id}")
    //TODO get Email from requesting users
    public Order updateOrder(@PathVariable("id") String orderId,
                             @RequestBody AlterOrderDto dto) {
        String email = "ranton497@gmail.com";
        Order order = mapper.mapAlterDtoToOrder(dto);
        order.setId(orderId);
        order.setUserEmail(email);
        return service.updateOrder(order);
    }
}
