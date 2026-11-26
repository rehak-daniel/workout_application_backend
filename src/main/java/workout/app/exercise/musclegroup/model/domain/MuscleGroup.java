package workout.app.exercise.musclegroup.model.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor

@Entity 
@Table (name = "muscle_groups",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_muscle_group_code", columnNames = "code"),
        @UniqueConstraint(name = "uk_muscle_group_name", columnNames = "name")
    }
)
public class MuscleGroup {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column (name = "code", nullable = false, length = 50)
    private String code;

    @Column (name = "name", nullable = false, length = 100)
    private String name;

    @Column (name = "body_region", nullable = false, length = 50)
    private String bodyRegion;
}
