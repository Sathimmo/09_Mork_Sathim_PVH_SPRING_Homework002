INSERT INTO students (student_name, email, phone_number)
VALUES ('Sathim', 'sathim@gmail.com', '0978909807'),
       ('Honda', 'honda@gmail.com', '0121111222'),
       ('Freda', 'freda1@gmail.com', '0929832109'),
       ('Chenda', 'chenda@gmail.com', '01219872'),
       ('Tola', 'tola@gmail.com', '0889021190'),
       ('Phanit', 'phanit2@gmail.com', '0987667876'),
       ('Rotha', 'rotha@gmail.com', '0965678112');

INSERT INTO instructors (instructor_name, email)
VALUES ('Kimhout', 'cherkimhout@gmail.com'),
       ('Thearith', 'cherthearith@gmail.com'),
       ('Reaksmey', 'chersmey123@gmail.com'),
       ('Loundy', 'cherloundy@gmail.com'),
       ('Kong Den', 'cherden123@gmail.com');

INSERT INTO courses (course_id, course_name, description, instructor_id)
VALUES (1,'Java','Advance', 1),
       (2,'Spring','Spring boot', 2),
       (3,'Git','Git', 3),
       (4,'Web','Frontend', 4),
       (5,'Database','postgresql', 5);


SELECT * FROM student_courses sc
    INNER JOIN courses c ON sc.course_id = c.course_id
WHERE student_id = 1;

