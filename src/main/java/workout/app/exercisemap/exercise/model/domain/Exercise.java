package workout.app.exercisemap.exercise.model.domain;

import workout.app.user.model.domain.User;
import lombok.*;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import java.time.Instant;

import workout.app.equipment.model.domain.Equipment;
import workout.app.exercisemap.exercisealternative.model.domain.ExerciseAlternative;
import workout.app.exercisemap.exerciseenvironment.model.domain.ExerciseEnvironment;
import workout.app.exercisemap.exercisemuscle.model.domain.ExerciseMuscle;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)

@Entity 
@Table (name = "exercises")
public class Exercise {
    
    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (name = "name", nullable = false, length = 150)
    private String name;

    @Column (name = "description", columnDefinition = "TEXT")
    private String description;

    @Column (name = "is_custom", nullable = false)
    private Boolean custom = false;

    @ManyToMany
    @JoinTable(
        name = "exercise_equipment",
        joinColumns = @JoinColumn(
         name = "exercise_id",
         foreignKey = @ForeignKey(name = "fk_exercise_equipment_exercise")
     ),
     inverseJoinColumns = @JoinColumn(
         name = "equipment_id",
         foreignKey = @ForeignKey(name = "fk_exercise_equipment_equipment")
        )
    )
    private Set<Equipment> equipments = new HashSet<>();

    @Column (name = "is_unilateral", nullable = false)
    private Boolean unilateral = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by_user_id", foreignKey = @ForeignKey(name = "fk_exercise_created_by_user"))
    private User createdByUser;

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ExerciseMuscle> muscles = new HashSet<>();

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ExerciseEnvironment> environments = new HashSet<>();

    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ExerciseAlternative> alternatives = new HashSet<>();

    @Column (name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist 
    protected void onCreate() {
        this.createdAt = Instant.now();
    }
}
