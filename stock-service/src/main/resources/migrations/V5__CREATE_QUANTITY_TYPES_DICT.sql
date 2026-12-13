CREATE TABLE stock_schema.quantity_types_dict
(
    type           VARCHAR(255)          NOT NULL,
    double_allowed BOOLEAN DEFAULT FALSE NOT NULL,
    CONSTRAINT pk_quantity_types_dict PRIMARY KEY (type)
);