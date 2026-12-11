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
