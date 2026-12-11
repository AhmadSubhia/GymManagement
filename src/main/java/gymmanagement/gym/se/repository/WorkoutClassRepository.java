
package gymmanagement.gym.se.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import gymmanagement.gym.se.entity.WorkoutClass;
import gymmanagement.gym.se.entity.Instructor;

import java.util.List;

public class WorkoutClassRepository {

    private final EntityManagerFactory emf;

    public WorkoutClassRepository(EntityManagerFactory emf) {
        this.emf = emf;
    }


    public void create(WorkoutClass workoutClass, int instructorId) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Instructor instructor =
                    em.getReference(Instructor.class, instructorId);

            workoutClass.setInstructor(instructor);
            em.persist(workoutClass);

            em.getTransaction().commit();

            System.out.println("Workout class created!");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                    "Could not create workout class", e
            );

        } finally {
            em.close();
        }
    }


    public WorkoutClass findById(int id) {
        EntityManager em = emf.createEntityManager();

        try {
            return em.find(WorkoutClass.class, id);

        } finally {
            em.close();
        }
    }


    public List<WorkoutClass> findAll() {
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                    "SELECT w FROM WorkoutClass w LEFT JOIN FETCH w.instructor",
                    WorkoutClass.class
            ).getResultList();

        } finally {
            em.close();
        }
    }


    public List<WorkoutClass> findByWeekday(String weekday) {
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                            "SELECT w FROM WorkoutClass w " +
                                    "LEFT JOIN FETCH w.instructor " +
                                    "WHERE w.weekday = :weekday " +
                                    "ORDER BY w.startTime",
                            WorkoutClass.class
                    )
                    .setParameter("weekday", weekday)
                    .getResultList();

        } finally {
            em.close();
        }
    }


    public void update(WorkoutClass workoutClass) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(workoutClass);

            em.getTransaction().commit();

            System.out.println("Workout class updated!");

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                    "Could not update workout class", e
            );

        } finally {
            em.close();
        }
    }


    public void delete(int id) {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            WorkoutClass workoutClass =
                    em.find(WorkoutClass.class, id);

            if (workoutClass != null) {
                em.remove(workoutClass);
                System.out.println("Workout class deleted!");
            } else {
                System.out.println("Workout class not found!");
            }

            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new RuntimeException(
                    "Could not delete workout class", e
            );

        } finally {
            em.close();
        }
    }
}
