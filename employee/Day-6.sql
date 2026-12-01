CREATE DATABASE IF NOT EXISTS day06_joins;
USE day06_joins;

DROP TABLE IF EXISTS employees;
DROP TABLE IF EXISTS departments;

CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50) NOT NULL
);

CREATE TABLE employees (
    employee_id INT PRIMARY KEY,
    employee_name VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2),
    department_id INT NULL,
    manager_id INT NULL,
    FOREIGN KEY (department_id) REFERENCES departments(department_id)
);

INSERT INTO departments (department_id, department_name) VALUES
(1, 'HR'),
(2, 'IT'),
(3, 'Finance'),
(4, 'Marketing');

INSERT INTO employees
(employee_id, employee_name, salary, department_id, manager_id) VALUES
(101, 'Arun',   45000.00, 1, NULL),
(102, 'Bala',   55000.00, 2, 101),
(103, 'Charan', 60000.00, 2, 101),
(104, 'Divya',  50000.00, 3, 102),
(105, 'Esha',   40000.00, 1, 102),
(106, 'Farhan', 35000.00, NULL, 103);

SELECT e.employee_id, e.employee_name, d.department_name
FROM employees AS e
INNER JOIN departments AS d
    ON e.department_id = d.department_id;

SELECT e.employee_id, e.employee_name, d.department_name
FROM employees AS e
LEFT JOIN departments AS d
    ON e.department_id = d.department_id;

SELECT e.employee_id, e.employee_name, d.department_name
FROM employees AS e
RIGHT JOIN departments AS d
    ON e.department_id = d.department_id;

SELECT e.employee_name, d.department_name
FROM employees AS e
CROSS JOIN departments AS d;

SELECT e.employee_name AS employee, m.employee_name AS manager
FROM employees AS e
LEFT JOIN employees AS m
    ON e.manager_id = m.employee_id;

SELECT e.employee_id, e.employee_name, d.department_name
FROM employees AS e
LEFT JOIN departments AS d
    ON e.department_id = d.department_id
UNION
SELECT e.employee_id, e.employee_name, d.department_name
FROM employees AS e
RIGHT JOIN departments AS d
    ON e.department_id = d.department_id;
