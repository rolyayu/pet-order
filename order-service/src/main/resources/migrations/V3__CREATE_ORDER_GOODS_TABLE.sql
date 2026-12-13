CREATE TABLE ORDER_SCHEMA.ORDER_GOODS (
    order_id varchar(50) not null ,
    art varchar(1000) not null ,
    quantity decimal(10,2) not null ,
    CONSTRAINT fk_orders_products
        FOREIGN KEY (order_id) REFERENCES ORDER_SCHEMA.ORDERS(id)
);