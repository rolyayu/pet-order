package org.rolyayu.orderservice.domain;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Setter
@Getter
@Table(name = "orders")
public class Order {
    @Id
    private String id = UUID.randomUUID().toString();

    private String userEmail;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @ElementCollection
    @CollectionTable(name = "order_goods", joinColumns = @JoinColumn(name = "order_id"), foreignKey = @ForeignKey(name = "order_goods_fk"))
    private Set<OrderGood> goods = new HashSet<>();

    @Enumerated(EnumType.STRING)
    private OrderStatus status;
}
