package workout.app.workoutmap.workoutplan.model.domain;

import jakarta.persistence.*;
import lombok.*;
import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.user.model.domain.User;
import workout.app.workoutmap.workoutplanexercise.model.domain.WorkoutPlanExercise;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor(access = AccessLevel.PROTECTED) 

@Entity 
@Table(name = "workout_plans")
public class WorkoutPlan {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_workout_plans_user"))
    private User user;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "environment", length = 30)
    private WorkoutEnvironment environment;

    @Column(name = "is_template", nullable = false)
    private Boolean template = false;

    @OneToMany(mappedBy = "workoutPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    private List<WorkoutPlanExercise> exercises = new ArrayList<>();

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;


    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;


    @PrePersist 
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
    }


    @PreUpdate 
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
