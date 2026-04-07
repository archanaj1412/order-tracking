CREATE DATABASE orderdb;
USE orderdb;

CREATE TABLE orders (
    order_id VARCHAR(50) PRIMARY KEY,
    status VARCHAR(50),
    location VARCHAR(100),
    eta VARCHAR(50)
);

INSERT INTO orders VALUES ('123', 'Shipped', 'Chennai Hub', '2 days');
