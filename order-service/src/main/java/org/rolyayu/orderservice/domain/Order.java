package org.rolyayu.orderservice.domain;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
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
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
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
@Cache(region = "default-query-results-region", usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE)
public class Order {
    @Id
    private String id = UUID.randomUUID().toString();

    @Column(name = "user_email", nullable = false)
    private String userEmail;

    @CreationTimestamp
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ElementCollection
    @Cache(region = "default-query-results-region", usage = CacheConcurrencyStrategy.NONSTRICT_READ_WRITE)
    @CollectionTable(name = "order_goods", joinColumns = @JoinColumn(name = "order_id"), foreignKey = @ForeignKey(name = "order_goods_fk"))
    private Set<OrderGood> goods = new HashSet<>();

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private OrderStatus status;
}
