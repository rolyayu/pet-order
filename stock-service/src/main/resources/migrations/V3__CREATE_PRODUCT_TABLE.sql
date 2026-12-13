CREATE TABLE stock_schema.products
(
    art             VARCHAR(255)                NOT NULL,
    created_at      TIMESTAMP WITHOUT TIME ZONE NOT NULL,
    quantity        numeric(38, 2) DEFAULT 0,
    quantity_type   VARCHAR(255),
    product_desc_id BIGINT,
    CONSTRAINT products_pkey PRIMARY KEY (art),
    CONSTRAINT products_desc_fk FOREIGN KEY (product_desc_id) REFERENCES product_base_description(id),
    CONSTRAINT products_desc_unique UNIQUE (product_desc_id)
);