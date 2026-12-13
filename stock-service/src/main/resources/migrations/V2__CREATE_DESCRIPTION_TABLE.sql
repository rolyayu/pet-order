CREATE SEQUENCE IF NOT EXISTS stock_schema.product_base_description_seq START WITH 1 INCREMENT BY 1;

CREATE TABLE stock_schema.product_base_description
(
    id                  BIGINT       NOT NULL,
    display_name        VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    CONSTRAINT product_base_description_pkey PRIMARY KEY (id)
);