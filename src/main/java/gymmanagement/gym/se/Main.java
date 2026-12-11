
package gymmanagement.gym.se;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import gymmanagement.gym.se.entity.WorkoutClass;
import gymmanagement.gym.se.repository.WorkoutClassRepository;

import java.util.List;
import java.util.HashMap;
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

            WorkoutClassRepository repository = new WorkoutClassRepository(emf);


            System.out.println("=== FIND BY ID ===");

            WorkoutClass workoutClass = repository.findById(2);

            if (workoutClass != null) {
                System.out.println("Workout found!");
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
                    System.out.println("Instructor: " + wc.getInstructor().getName());
                }
            }


            System.out.println("\n=== UPDATE WORKOUT CLASS ===");

            WorkoutClass classToUpdate = repository.findById(2);

            if (classToUpdate != null) {
                classToUpdate.setName("Advanced Pilates");
                classToUpdate.setMaxSpots(25);

                repository.update(classToUpdate);
                WorkoutClass updatedClass = repository.findById(2);

                System.out.println("Updated name: " + updatedClass.getName());
                System.out.println("Updated max spots: " + updatedClass.getMaxSpots());

            } else {
                System.out.println("Workout class not found!");
            }


            System.out.println("\n=== DELETE TEST ===");

            repository.delete(7);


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


        } finally {
            emf.close();
        }
    }
}
