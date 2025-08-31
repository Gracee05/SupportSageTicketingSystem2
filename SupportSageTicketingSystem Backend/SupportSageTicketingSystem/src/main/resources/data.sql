-- Initialize Departments (only if they don't exist)
INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Information Technology' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Information Technology') LIMIT 1;

INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Human Resources' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Human Resources') LIMIT 1;

INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Finance' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Finance') LIMIT 1;

INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Marketing' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Marketing') LIMIT 1;

INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Sales' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Sales') LIMIT 1;

INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Operations' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Operations') LIMIT 1;

INSERT INTO departments (department_name) 
SELECT * FROM (SELECT 'Customer Support' AS dept_name) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Customer Support') LIMIT 1;

-- Initialize Categories (only if they don't exist)
INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Hardware Issues' AS cat_name, 'Computer hardware problems and repairs' AS desc_text, 1 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Hardware Issues') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Software Issues' AS cat_name, 'Software installation and troubleshooting' AS desc_text, 1 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Software Issues') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Network Problems' AS cat_name, 'Network connectivity and configuration' AS desc_text, 1 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Network Problems') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Account Access' AS cat_name, 'User account creation and access issues' AS desc_text, 1 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Account Access') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Payroll Issues' AS cat_name, 'Salary and payment problems' AS desc_text, 3 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Payroll Issues') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Benefits Questions' AS cat_name, 'Health insurance and benefits inquiries' AS desc_text, 2 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Benefits Questions') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Marketing Tools' AS cat_name, 'Marketing software and campaign tools' AS desc_text, 4 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Marketing Tools') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Sales CRM' AS cat_name, 'Sales customer relationship management' AS desc_text, 5 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Sales CRM') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Order Processing' AS cat_name, 'Order management and processing' AS desc_text, 6 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Order Processing') LIMIT 1;

INSERT INTO categories (category_name, description, department_id) 
SELECT * FROM (SELECT 'Customer Complaints' AS cat_name, 'Customer service and complaint handling' AS desc_text, 7 AS dept_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Customer Complaints') LIMIT 1;

-- Initialize Roles (only if they don't exist)
INSERT INTO roles (role_name, description) 
SELECT * FROM (SELECT 'ADMIN' AS role_name, 'System administrator with full access' AS desc_text) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'ADMIN') LIMIT 1;

INSERT INTO roles (role_name, description) 
SELECT * FROM (SELECT 'MANAGER' AS role_name, 'Department manager with elevated privileges' AS desc_text) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'MANAGER') LIMIT 1;

INSERT INTO roles (role_name, description) 
SELECT * FROM (SELECT 'TECHNICIAN' AS role_name, 'IT support technician' AS desc_text) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'TECHNICIAN') LIMIT 1;

INSERT INTO roles (role_name, description) 
SELECT * FROM (SELECT 'USER' AS role_name, 'Regular system user' AS desc_text) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'USER') LIMIT 1;

-- Initialize Users (only if they don't exist)
INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'admin' AS username, '$2a$10$example' AS password, 'Admin' AS first_name, 'User' AS last_name, 'admin@company.com' AS email, true AS is_active, 1 AS role_id, 1 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'tech1' AS username, '$2a$10$example' AS password, 'John' AS first_name, 'Smith' AS last_name, 'john.smith@company.com' AS email, true AS is_active, 7 AS role_id, 1 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech1') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'tech2' AS username, '$2a$10$example' AS password, 'Jane' AS first_name, 'Doe' AS last_name, 'jane.doe@company.com' AS email, true AS is_active, 7 AS role_id, 1 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech2') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'tech3' AS username, '$2a$10$example' AS password, 'Mike' AS first_name, 'Johnson' AS last_name, 'mike.johnson@company.com' AS email, true AS is_active, 7 AS role_id, 2 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech3') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'tech4' AS username, '$2a$10$example' AS password, 'Sarah' AS first_name, 'Williams' AS last_name, 'sarah.williams@company.com' AS email, true AS is_active, 7 AS role_id, 3 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech4') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'tech5' AS username, '$2a$10$example' AS password, 'David' AS first_name, 'Brown' AS last_name, 'david.brown@company.com' AS email, true AS is_active, 7 AS role_id, 4 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech5') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'tech6' AS username, '$2a$10$example' AS password, 'Lisa' AS first_name, 'Davis' AS last_name, 'lisa.davis@company.com' AS email, true AS is_active, 7 AS role_id, 8 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech6') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'user1' AS username, '$2a$10$example' AS password, 'Alice' AS first_name, 'Brown' AS last_name, 'alice.brown@company.com' AS email, true AS is_active, 4 AS role_id, 3 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user1') LIMIT 1;

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT * FROM (SELECT 'user2' AS username, '$2a$10$example' AS password, 'Bob' AS first_name, 'Wilson' AS last_name, 'bob.wilson@company.com' AS email, true AS is_active, 4 AS role_id, 4 AS department_id) AS tmp
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user2') LIMIT 1;

-- Note: SLAs will be created automatically by the service when needed
