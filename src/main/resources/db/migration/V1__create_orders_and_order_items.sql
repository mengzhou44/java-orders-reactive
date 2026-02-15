-- Orders table: one row per order (customer snapshot and status)
CREATE TABLE orders (
    id          BIGSERIAL PRIMARY KEY,
    customer_name  VARCHAR(255) NOT NULL,
    customer_email VARCHAR(255) NOT NULL,
    order_status   VARCHAR(50)  NOT NULL,
    ordered_at     TIMESTAMPTZ  NOT NULL DEFAULT CURRENT_TIMESTAMP
);

-- Order line items: many items per order, order_id references orders
CREATE TABLE order_items (
    id           BIGSERIAL PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    quantity     INTEGER      NOT NULL CHECK (quantity > 0),
    unit_price   NUMERIC(19, 4) NOT NULL CHECK (unit_price >= 0),
    order_id     BIGINT       NOT NULL,
    CONSTRAINT fk_order_items_order
        FOREIGN KEY (order_id) REFERENCES orders (id) ON DELETE RESTRICT
);

CREATE INDEX idx_order_items_order_id ON order_items (order_id);

COMMENT ON TABLE orders IS 'Order header: customer and status';
COMMENT ON TABLE order_items IS 'Order line items linked to orders via order_id';
