DROP DATABASE IF EXISTS gymdb;
CREATE DATABASE gymdb;
USE gymdb;


CREATE TABLE instructor (
                            id INT AUTO_INCREMENT PRIMARY KEY,
                            name VARCHAR(100) NOT NULL,
                            phone VARCHAR(20)
);

-- 2. Create workout_class table
CREATE TABLE workout_class (
                               id INT AUTO_INCREMENT PRIMARY KEY,
                               name VARCHAR(100) NOT NULL,
                               weekday VARCHAR(20) NOT NULL,
                               start_time TIME NOT NULL,
                               max_spots INT NOT NULL,
                               instructor_id INT NOT NULL,

                               CONSTRAINT chk_max_spots
                                   CHECK (max_spots > 0),

                               CONSTRAINT fk_workout_instructor
                                   FOREIGN KEY (instructor_id)
                                       REFERENCES instructor(id)
);

-- 3. Insert test instructors
INSERT INTO instructor (name, phone)
VALUES
    ('Ahmed', '0701111111'),
    ('Omar', '0702222222'),
    ('Ali', '0703333333');

-- 4. Insert test workout classes
INSERT INTO workout_class
(name, weekday, start_time, max_spots, instructor_id)
VALUES
    ('Morning Yoga', 'Monday', '09:00:00', 15, 1),
    ('Power Training', 'Tuesday', '10:00:00', 20, 1),
    ('Fitness', 'Thursday', '18:00:00', 20, 2),
    ('Swimming', 'Friday', '16:00:00', 15, 2);

-- 5. Verify the data
SELECT * FROM instructor;

SELECT * FROM workout_class;

-- 6. Create member table
CREATE TABLE member (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        name VARCHAR(100) NOT NULL,
                        email VARCHAR(150) NOT NULL UNIQUE
);

-- 7. Create booking table
CREATE TABLE booking (
                         member_id INT NOT NULL,
                         workout_class_id INT NOT NULL,

                         PRIMARY KEY (member_id, workout_class_id),

                         FOREIGN KEY (member_id)
                             REFERENCES member(id),

                         FOREIGN KEY (workout_class_id)
                             REFERENCES workout_class(id)
);

-- 8. Insert test members
INSERT INTO member (name, email)
VALUES
    ('Ahmad', 'ahmad@example.com'),
    ('Omar', 'omar@example.com'),
    ('Sara', 'sara@example.com');

-- 9. Insert test bookings
INSERT INTO booking (member_id, workout_class_id)
VALUES
    (1, 1),
    (1, 2),
    (2, 1),
    (2, 3),
    (3, 2),
    (3, 4);

-- 10. Verify the data
SELECT * FROM member;

SELECT * FROM booking;

-- 11. Count bookings per workout class

SELECT
    wc.id,
    wc.name,
    COUNT(b.member_id) AS total_bookings
FROM workout_class wc
LEFT JOIN booking b
    ON wc.id = b.workout_class_id
GROUP BY wc.id, wc.name
ORDER BY wc.id;
