CREATE TABLE customers (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    age INTEGER NOT NULL
);

CREATE TABLE rejected_customers (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    reason VARCHAR(255) NOT NULL
);