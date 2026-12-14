ALTER TABLE stock_schema.quantity_types_dict
    ADD integer_only BOOLEAN DEFAULT TRUE;

ALTER TABLE stock_schema.quantity_types_dict
    ALTER COLUMN integer_only SET NOT NULL;

ALTER TABLE stock_schema.quantity_types_dict
    DROP COLUMN double_allowed;

UPDATE stock_schema.quantity_types_dict set integer_only = false where type = 'KILOS';