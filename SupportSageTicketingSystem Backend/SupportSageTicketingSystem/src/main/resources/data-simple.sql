-- Simple data initialization - only insert if not exists
-- This approach is more compatible with different MySQL versions

-- Departments
INSERT INTO departments (department_name) 
SELECT 'Information Technology' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Information Technology');

INSERT INTO departments (department_name) 
SELECT 'Human Resources' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Human Resources');

INSERT INTO departments (department_name) 
SELECT 'Finance' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Finance');

INSERT INTO departments (department_name) 
SELECT 'Marketing' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Marketing');

INSERT INTO departments (department_name) 
SELECT 'Sales' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Sales');

INSERT INTO departments (department_name) 
SELECT 'Operations' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Operations');

INSERT INTO departments (department_name) 
SELECT 'Customer Support' WHERE NOT EXISTS (SELECT 1 FROM departments WHERE department_name = 'Customer Support');

-- Categories
INSERT INTO categories (category_name, description, department_id) 
SELECT 'Hardware Issues', 'Computer hardware problems and repairs', 1 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Hardware Issues');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Software Issues', 'Software installation and troubleshooting', 1 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Software Issues');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Network Problems', 'Network connectivity and configuration', 1 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Network Problems');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Account Access', 'User account creation and access issues', 1 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Account Access');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Payroll Issues', 'Salary and payment problems', 3 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Payroll Issues');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Benefits Questions', 'Health insurance and benefits inquiries', 2 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Benefits Questions');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Marketing Tools', 'Marketing software and campaign tools', 4 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Marketing Tools');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Sales CRM', 'Sales customer relationship management', 5 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Sales CRM');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Order Processing', 'Order management and processing', 6 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Order Processing');

INSERT INTO categories (category_name, description, department_id) 
SELECT 'Customer Complaints', 'Customer service and complaint handling', 7 
WHERE NOT EXISTS (SELECT 1 FROM categories WHERE category_name = 'Customer Complaints');

-- Roles
INSERT INTO roles (role_name, description) 
SELECT 'ADMIN', 'System administrator with full access' 
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'ADMIN');

INSERT INTO roles (role_name, description) 
SELECT 'MANAGER', 'Department manager with elevated privileges' 
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'MANAGER');

INSERT INTO roles (role_name, description) 
SELECT 'TECHNICIAN', 'IT support technician' 
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'TECHNICIAN');

INSERT INTO roles (role_name, description) 
SELECT 'USER', 'Regular system user' 
WHERE NOT EXISTS (SELECT 1 FROM roles WHERE role_name = 'USER');

-- Users
INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT 'admin', '$2a$10$example', 'Admin', 'User', 'admin@company.com', true, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'admin');

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT 'tech1', '$2a$10$example', 'John', 'Smith', 'john.smith@company.com', true, 3, 1
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech1');

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT 'tech2', '$2a$10$example', 'Jane', 'Doe', 'jane.doe@company.com', true, 3, 1
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech2');

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT 'tech3', '$2a$10$example', 'Mike', 'Johnson', 'mike.johnson@company.com', true, 3, 2
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'tech3');

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT 'user1', '$2a$10$example', 'Alice', 'Brown', 'alice.brown@company.com', true, 4, 3
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user1');

INSERT INTO users (username, password, first_name, last_name, email, is_active, role_id, department_id) 
SELECT 'user2', '$2a$10$example', 'Bob', 'Wilson', 'bob.wilson@company.com', true, 4, 4
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'user2');

-- SLAs
INSERT INTO slas (sla_name, sla_description, sla_hours) 
SELECT 'High Priority SLA', '4 hour response time for high priority tickets', 4
WHERE NOT EXISTS (SELECT 1 FROM slas WHERE sla_name = 'High Priority SLA');

INSERT INTO slas (sla_name, sla_description, sla_hours) 
SELECT 'Medium Priority SLA', '8 hour response time for medium priority tickets', 8
WHERE NOT EXISTS (SELECT 1 FROM slas WHERE sla_name = 'Medium Priority SLA');

INSERT INTO slas (sla_name, sla_description, sla_hours) 
SELECT 'Low Priority SLA', '24 hour response time for low priority tickets', 24
WHERE NOT EXISTS (SELECT 1 FROM slas WHERE sla_name = 'Low Priority SLA');
