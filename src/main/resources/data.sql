-- Sample data for testing
CREATE TABLE customers (
    id INT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    total_spent DECIMAL(10,2)
);

INSERT INTO customers (id, name, email, total_spent) VALUES
(1, 'John Doe', 'john@example.com', 1500.00),
(2, 'Jane Smith', 'jane@example.com', 2300.50),
(3, 'Bob Johnson', 'bob@example.com', 950.25);

CREATE TABLE orders (
    id INT PRIMARY KEY,
    customer_id INT,
    order_date DATE,
    amount DECIMAL(10,2)
);

INSERT INTO orders (id, customer_id, order_date, amount) VALUES
(101, 1, '2026-01-15', 500.00),
(102, 1, '2026-02-20', 750.00),
(103, 2, '2026-01-10', 1200.00),
(104, 3, '2026-03-05', 450.25);
