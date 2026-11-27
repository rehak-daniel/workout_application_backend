package workout.app.exercisemap.exercisemuscle.model.domain;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import jakarta.persistence.Column;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.musclegroup.model.domain.MuscleGroup;
import workout.app.shared.enums.MuscleRole;

@Getter 
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity 
@Table (name = "exercise_muscles")
public class ExerciseMuscle {
    
    @EmbeddedId
    private ExerciseMuscleId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId ("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exercise_muscle_exercise"))
    private Exercise exercise;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId ("muscleGroupId")
    @JoinColumn(name = "muscle_group_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exercise_muscle_muscle_group"))
    private MuscleGroup muscleGroup;

    @Enumerated (EnumType.STRING)
    @Column (name = "muscle_role", nullable = false, length = 20)
    private MuscleRole muscleRole;

    @Column (name = "contribution_pct", nullable = false)
    private Integer contributionPct;


    @Embeddable
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class ExerciseMuscleId implements Serializable {
        
        @Column (name = "exercise_id")
        private Long exerciseId;

        @Column (name = "muscle_group_id")
        private Long muscleGroupId;
    }
}
