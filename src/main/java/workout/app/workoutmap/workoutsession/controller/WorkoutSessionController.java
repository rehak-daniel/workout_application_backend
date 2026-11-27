package workout.app.workoutmap.workoutsession.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.workoutmap.workoutsession.repository.WorkoutSessionRepository;

@RestController 
@RequiredArgsConstructor 
public class WorkoutSessionController {
    
    private final WorkoutSessionRepository workoutSessionRepository;
}
