
package gymmanagement.gym.se.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "instructor")
public class 	Instructor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String phone;

    @OneToMany(mappedBy = "instructor")
    private List<WorkoutClass> workoutClasses = new ArrayList<>();


    public Instructor() {
    }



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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<WorkoutClass> getWorkoutClasses() {
        return workoutClasses;
    }

    public void setWorkoutClasses(List<WorkoutClass> workoutClasses) {
        this.workoutClasses = workoutClasses;
    }

    // Add WorkoutClass
    public void addWorkoutClass(WorkoutClass workoutClass) {
        workoutClasses.add(workoutClass);
        workoutClass.setInstructor(this);
    }

    // Remove WorkoutClass
    public void removeWorkoutClass(WorkoutClass workoutClass) {
        if (workoutClasses.remove(workoutClass)) {
            workoutClass.setInstructor(null);
        }
    }
}
