# GymManagement

## Description

GymManagement is a Java application for managing gym workout classes, instructors, members, and bookings.

The application uses Jakarta Persistence (JPA) and Hibernate ORM to communicate with a MySQL database. It supports CRUD operations and relationships between entities.

## Technologies

- Java
- Jakarta Persistence (JPA)
- Hibernate ORM
- MySQL
- Maven
- HikariCP

## Project Structure

```text
GymManagement
│
├── src/main/java/gymmanagement/gym/se
│   ├── entity
│   │   ├── Instructor.java
│   │   ├── WorkoutClass.java
│   │   └── Member.java
│   │
│   ├── repository
│   │   └── WorkoutClassRepository.java
│   │
│   └── Main.java
│
├── src/main/resources
│   └── META-INF
│       └── persistence.xml
│
├── sql
│   └── create.sql
│
├── pom.xml
└── README.md
```

## Database

Database name: `gymdb`

The database contains four tables:

### 1. instructor

Stores information about gym instructors.

- `id` (Primary Key)
- `name`
- `phone`

### 2. workout_class

Stores information about workout classes.

- `id` (Primary Key)
- `name`
- `weekday`
- `start_time`
- `max_spots`
- `instructor_id` (Foreign Key)

### 3. member

Stores information about gym members.

- `id` (Primary Key)
- `name`
- `email` (Unique)

### 4. booking

Connects members with workout classes.

- `member_id` (Foreign Key)
- `workout_class_id` (Foreign Key)

The booking table uses a composite primary key consisting of `member_id` and `workout_class_id`.

This prevents the same member from booking the same workout class more than once.

## Entity Relationships

### Instructor and WorkoutClass

One instructor can teach multiple workout classes.

Each workout class belongs to one instructor.

JPA annotations:

- `@OneToMany(mappedBy = "instructor")`
- `@ManyToOne`
- `@JoinColumn`

### Member and WorkoutClass

Members and workout classes have a Many-to-Many relationship.

- One member can book multiple workout classes.
- One workout class can have multiple members.

The relationship is implemented using:

- `@ManyToMany`
- `@JoinTable`
- `mappedBy`

The WorkoutClass entity owns the relationship and defines the booking join table.

The Member entity uses `mappedBy = "members"`.

## Test Data

The database contains:

- 3 instructors.
- 4 initial workout classes.
- 3 members.
- At least 6 initial bookings.

The test data includes an instructor without any workout classes.

## Features

### WorkoutClass Management

- Create workout classes.
- Find a workout class by ID.
- Display all workout classes.
- Find workout classes by weekday.
- Update workout class information.
- Delete workout classes.

### Member and Booking Management

- Retrieve member information.
- Book a member into a workout class.
- Display all bookings for a member.
- Display all members registered in a workout class.
- Prevent duplicate bookings.
- Check available spots before creating a booking.

### Database Operations

- Transaction management.
- Commit and rollback.
- EntityManager management.
- JPQL queries with named parameters.
- Secure database password handling using environment variables.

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

Expected result with the original test data:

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

### 5. Count bookings per workout class

Uses LEFT JOIN and GROUP BY to count the number of bookings for each workout class, including classes without bookings.

```sql
SELECT
    wc.id,
    wc.name,
    COUNT(b.member_id) AS number_of_bookings
FROM workout_class wc
LEFT JOIN booking b
    ON wc.id = b.workout_class_id
GROUP BY wc.id, wc.name
ORDER BY wc.id;
```

### 6. Find all bookings for a member

Displays all workout classes booked by a specific member.

```sql
SELECT
    m.name AS member_name,
    wc.name AS workout_class,
    wc.weekday,
    wc.start_time
FROM booking b
JOIN member m
    ON b.member_id = m.id
JOIN workout_class wc
    ON b.workout_class_id = wc.id
WHERE m.id = 1;
```

### 7. Find all members in a workout class

Displays all members registered in a specific workout class.

```sql
SELECT
    wc.name AS workout_class,
    m.name AS member_name,
    m.email
FROM booking b
JOIN workout_class wc
    ON b.workout_class_id = wc.id
JOIN member m
    ON b.member_id = m.id
WHERE wc.id = 1;
```

## JPA and Hibernate

The application uses Jakarta Persistence to map Java entities to database tables.

Hibernate handles:

- Entity persistence.
- Database relationships.
- SQL generation.
- Transaction management.
- JPQL queries.

HikariCP is used for database connection pooling.

### Transaction Management

Database write operations use transactions.

The application uses:

- `begin()` to start a transaction.
- `commit()` to save changes.
- `rollback()` to undo changes if an error occurs.
- `close()` to release EntityManager resources.

## Security

The database password is not stored in the source code or README.

It is read from an environment variable:

```text
DB_PASSWORD
```

Set this variable in the IntelliJ Run Configuration before running the application.

## How to Run

1. Install Java and MySQL.
2. Open the project in IntelliJ IDEA.
3. Create the database using `sql/create.sql`.
4. Configure the database connection in `persistence.xml`.
5. Set the `DB_PASSWORD` environment variable in the IntelliJ Run Configuration.
6. Reload Maven dependencies if necessary.
7. Run the `Main` class.

## Testing

The Main class demonstrates:

- Creating a workout class.
- Finding a workout class by ID.
- Displaying all workout classes.
- Updating workout class information.
- Deleting a workout class.
- Finding workout classes by weekday.
- Creating a booking.
- Preventing duplicate bookings.
- Displaying all bookings for a member.
- Displaying all members in a workout class.

## Conclusion

GymManagement demonstrates database management using Java, JPA, Hibernate, and MySQL.

The project implements entity relationships, CRUD operations, Many-to-Many relationships, SQL queries, transaction handling, and secure database configuration.