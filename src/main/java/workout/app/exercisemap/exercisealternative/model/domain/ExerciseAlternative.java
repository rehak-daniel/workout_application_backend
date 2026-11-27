package workout.app.exercisemap.exercisealternative.model.domain;

import jakarta.persistence.*;
import lombok.*;
import workout.app.exercisemap.exercise.model.domain.Exercise;

import java.io.Serializable;

@Getter 
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity 
@Table (name = "exercise_alternatives")
public class ExerciseAlternative {
    
    @EmbeddedId
    private ExerciseAlternativeId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("exerciseId")
    @JoinColumn(name = "exercise_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exercise_alternative_exercise"))
    private Exercise exercise;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("alternativeExerciseId")
    @JoinColumn(name = "alternative_exercise_id", nullable = false, foreignKey = @ForeignKey(name = "fk_exercise_alternatives_alternative"))
    private Exercise alternativeExercise;

    @Column (name = "match_score", nullable = false)
    private Integer matchScore;

    @Embeddable
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    @EqualsAndHashCode
    public static class ExerciseAlternativeId implements Serializable {
        
        @Column (name = "exercise_id")
        private Long exerciseId;

        @Column (name = "alternative_exercise_id")
        private Long alternativeExerciseId;
    }
}
