package workout.app.workoutmap.workoutset.model.domain;

import jakarta.persistence.*;
import lombok.*;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.shared.enums.SetSide;
import workout.app.shared.enums.SetType;
import workout.app.workoutmap.workoutsession.model.domain.WorkoutSession;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;


@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor

@Entity
@Table(name = "workout_sets",
    indexes = {
        @Index(name = "idx_workout_sets_session_id", columnList = "workout_session_id"),
        @Index(name = "idx_workout_sets_exercise_id", columnList = "exercise_id")
    }
)
public class WorkoutSet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "workout_session_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_workout_sets_session")
    )
    @OnDelete(action = OnDeleteAction.CASCADE)
    private WorkoutSession workoutSession;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
        name = "exercise_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_workout_sets_exercise")
    )
    private Exercise exercise;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "replaced_from_exercises_id",
        foreignKey = @ForeignKey(name = "fk_workout_sets_replaced_from_exercise")
    )
    private Exercise replacedFromExercise;

    @Column(name = "set_number", nullable = false)
    private Integer setNumber;

    @Enumerated(EnumType.STRING)
    @Column(name = "set_type", nullable = false, length = 20)
    private SetType setType = SetType.WORKSET;

    @Enumerated(EnumType.STRING)
    @Column(name = "side", nullable = false, length = 10)
    private SetSide side = SetSide.BOTH;

    @Column(name = "weight_kg", precision = 6, scale = 2)
    private BigDecimal weightKg;

    @Column(name = "reps")
    private Integer reps;

    @Column(name = "duration_seconds")
    private Integer durationSeconds;

    @Column(name = "rpe", precision = 3, scale = 1)
    private BigDecimal rpe;

    @Column(name = "completed_at", nullable = false)
    private Instant completedAt;

    @PrePersist
    protected void onCreate() {
        if (this.completedAt == null) {
            this.completedAt = Instant.now();
        }
    }
}
