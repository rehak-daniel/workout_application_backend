package workout.app.equipment.model.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
    name = "equipment",
    uniqueConstraints = {
        @UniqueConstraint(name = "uk_equipment_code", columnNames = "code"),
        @UniqueConstraint(name = "uk_equipment_name", columnNames = "name")
    }
)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
public class Equipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", nullable = false, length = 50)
    private String code;

    @Column(name = "name", nullable = false, length = 100)
    private String name;
}
