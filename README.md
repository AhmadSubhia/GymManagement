# GymManagement

## Description
A Java application for managing gym workout classes and instructors.

## Technologies
- Java
- Jakarta Persistence (JPA)
- Hibernate ORM
- MySQL
- Maven
- HikariCP

## Project Structure
- `entity`: Contains Instructor and WorkoutClass entities.
- `repository`: Contains WorkoutClassRepository for database operations.
- `sql/create.sql`: SQL script for creating the database and tables.
- `persistence.xml`: JPA and database configuration.

## Features
- Create workout classes.
- Find a workout class by ID.
- Display all workout classes.
- Find workout classes by weekday.
- Update workout class information.
- Delete workout classes.

## Database
Database name: `gymdb`

The database contains two tables:
- `instructor`
- `workout_class`

The `instructor` table stores instructor information.
The `workout_class` table stores workout classes and references instructors through a foreign key.

## SQL Queries

### 1. Find workout classes by weekday
Displays workout classes for a specific weekday, sorted by start time.

```sql
SELECT *
FROM workout_class
WHERE weekday = 'Monday'
ORDER BY start_time;
```

### 2. Find workout classes with instructor names
Uses JOIN to display each workout class together with its instructor.

```sql
SELECT
    wc.name AS workout_class,
    wc.weekday,
    i.name AS instructor_name
FROM workout_class wc
JOIN instructor i
    ON wc.instructor_id = i.id;
```

### 3. Count workout classes per instructor
Uses LEFT JOIN and GROUP BY to count the number of classes for each instructor, including instructors without classes.

```sql
SELECT
    i.id,
    i.name,
    COUNT(wc.id) AS number_of_classes
FROM instructor i
LEFT JOIN workout_class wc
    ON i.id = wc.instructor_id
GROUP BY i.id, i.name;
```

Expected result with the test data:

| Instructor | Number of classes |
|---|---:|
| Ahmed | 2 |
| Omar | 2 |
| Ali | 0 |

### 4. Find instructors without workout classes
Uses LEFT JOIN to find instructors who do not have any workout classes.

```sql
SELECT
    i.id,
    i.name
FROM instructor i
LEFT JOIN workout_class wc
    ON i.id = wc.instructor_id
WHERE wc.id IS NULL;
```

Expected result: Ali.

## How to Run
1. Create the MySQL database using `sql/create.sql`.
2. Set the `DB_PASSWORD` environment variable in the IntelliJ Run Configuration.
3. Run the `Main` class from IntelliJ IDEA.

**Note:** Do not store database passwords or other secrets in the repository or README file.
