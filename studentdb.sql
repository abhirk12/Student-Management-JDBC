
---

## 📄 studentdb.sql

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS studentdb;
USE studentdb;

-- Create students table with constraints
CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(50) NOT NULL,
    marks INT CHECK (marks >= 0 AND marks <= 100)
);

-- Insert sample data
INSERT INTO students (name, course, marks) VALUES
('Rahul Sharma', 'Computer Science', 85),
('Sneha Patil', 'Mechanical Engineering', 78),
('Amit Verma', 'Electronics', 92);
