
-- ==========================================
-- COLLEGE MANAGEMENT SYSTEM
-- ==========================================

-- 1. CREATE DATABASE

CREATE DATABASE college_db;

USE college_db;


-- 2. CREATE TABLES


-- STUDENTS TABLE

CREATE TABLE students (

    student_id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    city VARCHAR(50) NOT NULL

);


-- DEPARTMENTS TABLE

CREATE TABLE departments (

    department_id INT AUTO_INCREMENT PRIMARY KEY,
    department_name VARCHAR(100) NOT NULL,
    hod_name VARCHAR(100) NOT NULL

);


-- COURSES TABLE

CREATE TABLE courses (

    course_id INT AUTO_INCREMENT PRIMARY KEY,
    department_id INT NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    credits INT NOT NULL,

    CONSTRAINT fk_courses_department
    FOREIGN KEY (department_id)
    REFERENCES departments(department_id)

);


-- ENROLLMENTS TABLE

CREATE TABLE enrollments (

    enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrollment_date DATE NOT NULL,
    status VARCHAR(30) NOT NULL,

    CONSTRAINT fk_enrollments_student
    FOREIGN KEY (student_id)
    REFERENCES students(student_id),

    CONSTRAINT fk_enrollments_course
    FOREIGN KEY (course_id)
    REFERENCES courses(course_id)

);


-- FEES TABLE

CREATE TABLE fees (

    fee_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_status VARCHAR(30) NOT NULL,

    CONSTRAINT fk_fees_student
    FOREIGN KEY (student_id)
    REFERENCES students(student_id)

);


-- ==========================================
-- 3. INSERT SAMPLE DATA
-- ==========================================


-- INSERT INTO STUDENTS

INSERT INTO students (student_name, email, city)
VALUES
('Manvitha', 'manvitha@gmail.com', 'Vijayawada'),
('Rahul', 'rahul@gmail.com', 'Hyderabad'),
('Priya', 'priya@gmail.com', 'Chennai'),
('Arjun', 'arjun@gmail.com', 'Bangalore');


-- INSERT INTO DEPARTMENTS

INSERT INTO departments (department_name, hod_name)
VALUES
('Computer Science', 'Dr. Kumar'),
('Electronics', 'Dr. Ramesh'),
('Mechanical', 'Dr. Suresh');


-- INSERT INTO COURSES

INSERT INTO courses (department_id, course_name, credits)
VALUES
(1, 'Java Programming', 4),
(1, 'Database Management', 4),
(2, 'Digital Electronics', 3),
(3, 'Thermodynamics', 4);


-- INSERT INTO ENROLLMENTS

INSERT INTO enrollments
(student_id, course_id, enrollment_date, status)
VALUES
(1, 1, '2026-12-01', 'Active'),
(1, 2, '2026-12-02', 'Active'),
(2, 1, '2026-12-03', 'Completed'),
(3, 3, '2026-12-04', 'Active'),
(4, 4, '2026-12-05', 'Active');


-- INSERT INTO FEES

INSERT INTO fees (student_id, amount, payment_status)
VALUES
(1, 50000.00, 'Paid'),
(2, 45000.00, 'Pending'),
(3, 50000.00, 'Paid'),
(4, 48000.00, 'Paid');


-- ==========================================
-- 4. DISPLAY TABLE RECORDS
-- ==========================================

SELECT * FROM students;

SELECT * FROM departments;

SELECT * FROM courses;

SELECT * FROM enrollments;

SELECT * FROM fees;


-- ==========================================
-- 5. JOIN QUERY
-- DISPLAY STUDENT COURSE DETAILS
-- ==========================================

SELECT
    students.student_name,
    courses.course_name,
    enrollments.enrollment_date,
    enrollments.status
FROM enrollments
JOIN students
ON enrollments.student_id = students.student_id
JOIN courses
ON enrollments.course_id = courses.course_id;


-- ==========================================
-- 6. DISPLAY STUDENT FEE DETAILS
-- ==========================================

SELECT
    students.student_name,
    fees.amount,
    fees.payment_status
FROM students
JOIN fees
ON students.student_id = fees.student_id;


-- ==========================================
-- END OF COLLEGE MANAGEMENT SYSTEM
-- ==========================================
