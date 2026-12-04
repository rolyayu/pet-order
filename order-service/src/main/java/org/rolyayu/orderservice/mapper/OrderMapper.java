package org.rolyayu.orderservice.mapper;

import org.rolyayu.orderservice.domain.Order;
import org.rolyayu.orderservice.domain.OrderGood;
import org.rolyayu.orderservice.domain.OrderStatus;
import org.rolyayu.orderservice.dto.AlterOrderDto;
import org.rolyayu.orderservice.orders.Good;
import org.rolyayu.orderservice.orders.OrderCreatedEvent;
import org.rolyayu.orderservice.orders.OrderUpdatedEvent;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class OrderMapper {
    public Order mapAlterDtoToOrder(AlterOrderDto dto) {
        Order order = new Order();
        order.setStatus(OrderStatus.CREATED);
        Set<OrderGood> orderGoods = dto.getGoods().stream().map(good -> {
            OrderGood orderGood = new OrderGood();
            orderGood.setArt(good.getArt());
            orderGood.setQuantity(good.getQuantity());
            return orderGood;
        }).collect(Collectors.toSet());
        order.setGoods(orderGoods);
        return order;
    }

    public OrderCreatedEvent mapOrderToCreatedEvent(Order order) {
        OrderCreatedEvent event = new OrderCreatedEvent();
        event.setId(order.getId());
        event.setCreatedAt(order.getCreatedAt());
        event.setStatus(order.getStatus().toString());
        event.setEmail(order.getUserEmail());
        event.setGoods(order.getGoods().stream().map(orderGood -> {
            Good good = new Good();
            good.setGoodArt(orderGood.getArt());
            good.setQuantity(orderGood.getQuantity());
            return good;
        }).collect(Collectors.toList()));
        return event;
    }

    public OrderUpdatedEvent mapOrderToUpdatedEvent(Order order) {
        OrderUpdatedEvent event = new OrderUpdatedEvent();
        event.setId(order.getId());
        event.setEmail(order.getUserEmail());
        event.setGoods(order.getGoods().stream().map(orderGood -> {
            Good good = new Good();
            good.setGoodArt(orderGood.getArt());
            good.setQuantity(orderGood.getQuantity());
            return good;
        }).collect(Collectors.toList()));
        return event;
    }
}
