CREATE DATABASE IF NOT EXISTS normalization_3nf_bcnf;
USE normalization_3nf_bcnf;

DROP TABLE IF EXISTS student_course;
DROP TABLE IF EXISTS course_instructor;
DROP TABLE IF EXISTS enrollment;

CREATE TABLE enrollment (
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    instructor_id INT NOT NULL,
    UNIQUE (student_id, course_id),
    UNIQUE (student_id, instructor_id)
);

INSERT INTO enrollment (student_id, course_id, instructor_id) VALUES
(1, 101, 501),
(2, 101, 501),
(1, 102, 502),
(3, 103, 503),
(2, 102, 502);

SELECT * FROM enrollment;

CREATE TABLE course_instructor (
    course_id INT PRIMARY KEY,
    instructor_id INT NOT NULL
);

CREATE TABLE student_course (
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (student_id, course_id),
    FOREIGN KEY (course_id) REFERENCES course_instructor(course_id)
);

INSERT INTO course_instructor (course_id, instructor_id)
SELECT DISTINCT course_id, instructor_id
FROM enrollment;

INSERT INTO student_course (student_id, course_id)
SELECT student_id, course_id
FROM enrollment;

SELECT * FROM course_instructor;

SELECT * FROM student_course;

SELECT
    sc.student_id,
    sc.course_id,
    ci.instructor_id
FROM student_course AS sc
INNER JOIN course_instructor AS ci
    ON sc.course_id = ci.course_id;

DROP TABLE enrollment;
