package workout.app.workoutmap.workoutplan.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.workoutmap.workoutplan.service.WorkoutPlanService;

@RestController 
@RequiredArgsConstructor 
public class WorkoutPlanController {

    private final WorkoutPlanService workoutPlanService;

}
