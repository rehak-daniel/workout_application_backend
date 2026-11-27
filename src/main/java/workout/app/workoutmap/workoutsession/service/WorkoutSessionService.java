package workout.app.workoutmap.workoutsession.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.workoutmap.workoutsession.repository.WorkoutSessionRepository;

@Service 
@RequiredArgsConstructor 
@Transactional(readOnly = true)
public class WorkoutSessionService {

    private final WorkoutSessionRepository workoutSessionRepository;

}
