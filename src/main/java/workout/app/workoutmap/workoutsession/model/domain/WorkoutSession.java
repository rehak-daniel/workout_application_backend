package workout.app.workoutmap.workoutsession.model.domain;

import jakarta.persistence.*;
import lombok.*;
import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.user.model.domain.User;
import workout.app.workoutmap.workoutplan.model.domain.WorkoutPlan;
import workout.app.workoutmap.workoutset.model.domain.WorkoutSet;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity 
@Table(name = "workout_sessions",
    indexes = {
        @Index(name = "idx_workout_sessios_user_started_at", columnList = "user_id, started_at")
    }
)
public class WorkoutSession {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id",
        nullable = false,
        foreignKey = @ForeignKey(name = "fk_workout_sessions_user")
    )
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_plan_id",
        foreignKey = @ForeignKey(name = "fk_workout_session_plan")
    )
    private WorkoutPlan workoutPlan;

    @Enumerated(EnumType.STRING)
    @Column(name = "environment", nullable = false, length = 30)
    private WorkoutEnvironment environment;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @OneToMany(mappedBy = "workoutSession", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("setNumber ASC")
    private List<WorkoutSet> sets = new ArrayList<>();


    @PrePersist 
    protected void onCreate() {
        if (this.startedAt == null) {
            this.startedAt = Instant.now();
        }
    }
}
