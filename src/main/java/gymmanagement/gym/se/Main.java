package gymmanagement.gym.se;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import gymmanagement.gym.se.entity.Member;
import gymmanagement.gym.se.entity.WorkoutClass;
import gymmanagement.gym.se.repository.WorkoutClassRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {


        String dbPassword = System.getenv("DB_PASSWORD");

        if (dbPassword == null || dbPassword.isBlank()) {
            throw new IllegalStateException(
                    "DB_PASSWORD environment variable is missing!"
            );
        }

        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.password", dbPassword);

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("gymPU", properties);

        try {

            WorkoutClassRepository repository =
                    new WorkoutClassRepository(emf);



            System.out.println("\n=== CREATE WORKOUT CLASS ===");


            List<WorkoutClass> existingClasses = repository.findAll();

            for (WorkoutClass wc : existingClasses) {
                if ("CRUD Test".equals(wc.getName())) {
                    repository.delete(wc.getId());
                }
            }

            WorkoutClass testClass = new WorkoutClass();
            testClass.setName("CRUD Test");
            testClass.setWeekday("Friday");
            testClass.setStartTime(java.time.LocalTime.of(18, 0));
            testClass.setMaxSpots(15);

            repository.create(testClass, 1);

            System.out.println("CRUD Test class created successfully!");



            System.out.println("\n=== FIND BY ID ===");

            WorkoutClass workoutClass = repository.findById(2);

            if (workoutClass != null) {
                System.out.println("ID: " + workoutClass.getId());
                System.out.println("Name: " + workoutClass.getName());
                System.out.println("Weekday: " + workoutClass.getWeekday());
            } else {
                System.out.println("Workout class not found!");
            }



            System.out.println("\n=== ALL WORKOUT CLASSES ===");

            List<WorkoutClass> workoutClasses = repository.findAll();

            for (WorkoutClass wc : workoutClasses) {

                System.out.println("----------------------");
                System.out.println("ID: " + wc.getId());
                System.out.println("Name: " + wc.getName());
                System.out.println("Weekday: " + wc.getWeekday());

                if (wc.getInstructor() != null) {
                    System.out.println(
                            "Instructor: " + wc.getInstructor().getName()
                    );
                }
            }


            System.out.println("\n=== UPDATE WORKOUT CLASS ===");

            WorkoutClass classToUpdate = repository.findById(2);

            if (classToUpdate != null) {

                classToUpdate.setName("Advanced Pilates");
                classToUpdate.setMaxSpots(25);

                repository.update(classToUpdate);

                System.out.println("Workout class updated successfully!");

            } else {
                System.out.println("Workout class not found!");
            }



            System.out.println("\n=== DELETE TEST ===");

            List<WorkoutClass> allClasses = repository.findAll();

            WorkoutClass classToDelete = allClasses.stream()
                    .filter(wc -> "CRUD Test".equals(wc.getName()))
                    .max(java.util.Comparator.comparingInt(
                            WorkoutClass::getId
                    ))
                    .orElse(null);

            if (classToDelete != null) {

                repository.delete(classToDelete.getId());

                System.out.println("CRUD Test deleted successfully!");

            } else {
                System.out.println("Class not found!");
            }



            System.out.println("\n=== FIND BY WEEKDAY ===");

            List<WorkoutClass> mondayClasses =
                    repository.findByWeekday("Monday");

            for (WorkoutClass wc : mondayClasses) {

                System.out.println(
                        wc.getName() + " - " +
                                wc.getWeekday() + " - " +
                                wc.getStartTime()
                );
            }


            System.out.println("\n=== CREATE BOOKING ===");

            EntityManager em = emf.createEntityManager();

            try {

                em.getTransaction().begin();

                Member member = em.find(Member.class, 1);
                WorkoutClass bookingClass =
                        em.find(WorkoutClass.class, 3);

                if (member != null && bookingClass != null) {

                    if (!bookingClass.getMembers().contains(member)) {

                        if (bookingClass.getMembers().size()
                                < bookingClass.getMaxSpots()) {

                            bookingClass.addMember(member);

                            System.out.println(
                                    member.getName() + " booked " +
                                            bookingClass.getName()
                            );

                        } else {
                            System.out.println("Class is fully booked!");
                        }

                    } else {
                        System.out.println(
                                "Member already booked this class!"
                        );
                    }

                } else {
                    System.out.println(
                            "Member or workout class not found!"
                    );
                }

                em.getTransaction().commit();

            } catch (Exception e) {

                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }

                e.printStackTrace();

            } finally {
                em.close();
            }



            System.out.println("\n=== MEMBER BOOKINGS ===");

            EntityManager em2 = emf.createEntityManager();

            try {

                Member member = em2.find(Member.class, 1);

                if (member != null) {

                    System.out.println("Member: " + member.getName());

                    for (WorkoutClass wc : member.getWorkoutClasses()) {

                        System.out.println(
                                wc.getName() + " - " + wc.getWeekday()
                        );
                    }

                } else {
                    System.out.println("Member not found!");
                }

            } finally {
                em2.close();
            }



            System.out.println("\n=== CLASS MEMBERS ===");

            EntityManager em3 = emf.createEntityManager();

            try {

                WorkoutClass wc = em3.find(WorkoutClass.class, 3);

                if (wc != null) {

                    System.out.println("Class: " + wc.getName());

                    for (Member m : wc.getMembers()) {

                        System.out.println(
                                m.getName() + " - " + m.getEmail()
                        );
                    }

                } else {
                    System.out.println("Workout class not found!");
                }

            } finally {
                em3.close();
            }

        } finally {
            emf.close();
        }
    }
}