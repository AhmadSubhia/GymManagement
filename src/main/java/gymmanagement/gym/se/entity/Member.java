package gymmanagement.gym.se.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "member")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String email;

    // Many-to-Many relationship with WorkoutClass
    @ManyToMany(mappedBy = "members")
    private Set<WorkoutClass> workoutClasses = new HashSet<>();

    public Member() {
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<WorkoutClass> getWorkoutClasses() {
        return workoutClasses;
    }

    public void setWorkoutClasses(Set<WorkoutClass> workoutClasses) {
        this.workoutClasses = workoutClasses;
    }
}
