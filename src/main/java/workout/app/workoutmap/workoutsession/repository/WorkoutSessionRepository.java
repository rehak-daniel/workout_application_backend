package workout.app.workoutmap.workoutsession.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutsession.model.domain.WorkoutSession;

public interface WorkoutSessionRepository extends JpaRepository<WorkoutSession, Long> {

}
