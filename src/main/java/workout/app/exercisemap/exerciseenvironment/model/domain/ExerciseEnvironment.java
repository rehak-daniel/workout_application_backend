package workout.app.exercisemap.exerciseenvironment.model.domain;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.shared.enums.WorkoutEnvironment;

@Getter 
@Setter 
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity 
@Table (name = "exercise_environments")
public class ExerciseEnvironment {
    
    @EmbeddedId 
    private ExerciseEnvironmentId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId ("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exercise_environment_exercise"))
    private Exercise exercise;


    @Embeddable 
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class ExerciseEnvironmentId implements Serializable {
        
        @Column (name = "exercise_id")
        private Long exerciseId;

        @Enumerated (EnumType.STRING)
        @Column (name = "environment", nullable = false, length = 30)
        private WorkoutEnvironment environment;
    }
}
