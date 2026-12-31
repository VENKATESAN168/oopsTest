CREATE DATABASE IF NOT EXISTS staff_db;
USE staff_db;

CREATE TABLE IF NOT EXISTS staff (
    staff_id VARCHAR(50) PRIMARY KEY,
    staff_name VARCHAR(100) NOT NULL,
    staff_role VARCHAR(50) NOT NULL,
    staff_password VARCHAR(255) NOT NULL,
    staff_email VARCHAR(100) NOT NULL
);
