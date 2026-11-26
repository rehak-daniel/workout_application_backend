package workout.app.user.model.domain;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import workout.app.shared.WorkoutEnvironment;

@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor

@Entity
@Table(name = "user_equipment")
public class UserEquipment {

    @EmbeddedId
    private UserEquipmentId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId ("userId")
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_equipment_user"))
    private User user;

    @Embeddable
    @Getter 
    @Setter
    @AllArgsConstructor 
    @NoArgsConstructor
    @EqualsAndHashCode 
    public static class UserEquipmentId implements Serializable {

        @Column(name = "user_id")
        private Long userId;

        @Enumerated (EnumType.STRING)
        @Column(name = "environment", nullable = false, length = 30)
        private WorkoutEnvironment environment;

        @Column(name = "equipment", nullable = false, length = 80)
        private String equipment; 
    }

}
