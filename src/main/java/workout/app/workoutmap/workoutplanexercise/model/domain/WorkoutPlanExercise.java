package workout.app.workoutmap.workoutplanexercise.model.domain;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.*;
import lombok.*;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.workoutmap.workoutplan.model.domain.WorkoutPlan;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity
@Table(name = "workout_plan_exercises", 
       uniqueConstraints = {
            @UniqueConstraint(
                name = "uk_workout_plan_exercises_plan_sort",
                columnNames = {"workout_plan_id", "sort_order"}
            )                  
    }
)
public class WorkoutPlanExercise {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "workout_plan_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_workout_plan_exercises_plan")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private WorkoutPlan workoutPlan;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "exercise_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_workout_plan_exercises_exercise")
    )
    private Exercise exercise;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @Column(name = "target_sets")
    private Integer targetSets;

    @Column(name = "target_reps")
    private Integer targetReps;

    @Column(name = "rest_seconds")
    private Integer restSeconds;
}
