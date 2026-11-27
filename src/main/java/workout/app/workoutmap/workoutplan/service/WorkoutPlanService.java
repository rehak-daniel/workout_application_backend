package workout.app.workoutmap.workoutplan.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.workoutmap.workoutplan.repository.WorkoutPlanRepository;

@Service 
@RequiredArgsConstructor 
@Transactional(readOnly = true)
public class WorkoutPlanService {

    private final WorkoutPlanRepository workoutPlanRepository;

}
