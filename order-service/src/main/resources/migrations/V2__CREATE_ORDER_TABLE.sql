CREATE TABLE ORDER_SCHEMA.ORDERS (
    ID varchar(50) primary key ,
    user_email varchar(100) not null ,
    created_at timestamp default now() not null ,
    updated_at timestamp,
    status varchar(20)
)