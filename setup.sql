-- ╔══════════════════════════════════════════════════════════╗
-- ║     MySQL Setup Script — Student Management System       ║
-- ║     Run this ONCE before starting the application        ║
-- ╚══════════════════════════════════════════════════════════╝

-- Step 1: Create the database schema
CREATE DATABASE IF NOT EXISTS test
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- Step 2: Switch to the schema
USE test;

-- Step 3: (Optional) Create the table manually
--   Hibernate will auto-create it via hbm2ddl.auto=update,
--   but you can pre-create it for clarity.
CREATE TABLE IF NOT EXISTS students (
    id     INT          NOT NULL AUTO_INCREMENT,
    name   VARCHAR(100) NOT NULL,
    email  VARCHAR(150) NOT NULL UNIQUE,
    course VARCHAR(100) NOT NULL,
    PRIMARY KEY (id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4;

-- Step 4: Verify
DESCRIBE students;
SELECT * FROM students;
