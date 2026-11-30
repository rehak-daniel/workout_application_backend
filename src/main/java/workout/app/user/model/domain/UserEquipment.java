package workout.app.user.model.domain;
import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

import workout.app.equipment.model.domain.Equipment;
import workout.app.shared.enums.WorkoutEnvironment;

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

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
        @MapsId("equipmentId")
        @JoinColumn(
         name = "equipment_id",
         nullable = false,
            foreignKey = @ForeignKey(name = "fk_user_equipment_equipment")
        )
        private Equipment equipment;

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

        @Column(name = "equipment_id")
        private Long equipmentId;
    }

}
