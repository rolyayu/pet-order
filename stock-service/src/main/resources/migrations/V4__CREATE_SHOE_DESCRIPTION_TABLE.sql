CREATE TABLE stock_schema.shoe_description
(
    color     VARCHAR(255) NOT NULL ,
    fullness  VARCHAR(255) NOT NULL ,
    mat_upper VARCHAR(255) NOT NULL ,
    size      DOUBLE PRECISION NOT NULL,
    id        BIGINT           NOT NULL,
    CONSTRAINT shoe_description_pkey PRIMARY KEY (id),
    CONSTRAINT shoe_description_fk FOREIGN KEY (id) REFERENCES product_base_description(id)
);