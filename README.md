# JDBC-Garage-Billing-Console-App

A Java console-based Garage Billing application using JDBC and MySQL (`garage_db`).

## Features
1. **Add Customer with Vehicle** — Saves customer and vehicle details in MySQL.
2. **Generate Invoice** — Creates invoice entries for selected services on a customer's vehicle.
3. **Show Invoices** — Displays all generated invoices.
4. **Exit**

## Database Setup (`garage_db`)
Run the following SQL in MySQL before starting the application:

```sql
CREATE DATABASE IF NOT EXISTS garage_db;
USE garage_db;

CREATE TABLE customer (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(20),
    phone VARCHAR(15)
);

CREATE TABLE vehicles (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    number_plate VARCHAR(15),
    model VARCHAR(10),
    FOREIGN KEY (customer_id) REFERENCES customer(id)
);

CREATE TABLE services (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    description VARCHAR(50),
    cost DOUBLE
);

CREATE TABLE invoices (
    id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    customer_id INT,
    vehicle_id INT,
    service_id INT,
    date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (customer_id) REFERENCES customer(id),
    FOREIGN KEY (vehicle_id) REFERENCES vehicles(id),
    FOREIGN KEY (service_id) REFERENCES services(id)
);

INSERT INTO services (description, cost) VALUES
('oil change', 1500),
('engine repair', 5000),
('washing', 500),
('tyre replacement', 3000);
```

## Configuration & Run
- Update MySQL credentials in `src/main/java/org/project1/config/DbConfig.java` if needed (`URL`, `USER`, `PASS`).
- Build with Maven:
  ```bash
  mvn compile
  ```
- Run the main class: `org.project1.APP`
