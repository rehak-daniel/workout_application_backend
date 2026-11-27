package workout.app.user.model.domain;

import jakarta.persistence.*;
import lombok.*;
import workout.app.shared.enums.UnitSystem;
import java.time.Instant;


@Getter 
@Setter
@AllArgsConstructor 
@NoArgsConstructor

@Entity 
@Table(name = "users",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "username"),
        @UniqueConstraint(columnNames = "email")
    }
)
public class User {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "username", nullable = false, length = 60)
    private String username;

    @Column(name = "email", nullable = false, length = 150)
    private String email;

    @Column(name = "password", nullable = false, length = 255)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column (name = "unit_system", nullable = false, length = 20)
    private UnitSystem unitSystem = UnitSystem.METRIC;

    @Column (name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column (name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    protected void onCreate() {
        Instant now = Instant.now();
        this.createdAt = now;
        this.updatedAt = now;
        if (this.unitSystem == null) {
            this.unitSystem = UnitSystem.METRIC;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = Instant.now();
    }
}
