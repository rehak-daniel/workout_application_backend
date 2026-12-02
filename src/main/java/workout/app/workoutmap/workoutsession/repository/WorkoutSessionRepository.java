package workout.app.workoutmap.workoutsession.repository;

import java.time.Instant;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutsession.model.domain.WorkoutSession;
import java.util.List;
import java.util.Optional;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {
    List<WorkoutSession> findByUserIdOrderByStartedAtDesc(Long userId); 

    List<WorkoutSession> findByUserIdAndStartedAtBetweenOrderByStartedAtAsc( 
        Long userId,
        Instant from, 
        Instant to 
    ); 

    Optional<WorkoutSession> findByIdAndUserId(Long id, Long userId); 
}
