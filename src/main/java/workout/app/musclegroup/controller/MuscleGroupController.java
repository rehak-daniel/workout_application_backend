package workout.app.musclegroup.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.musclegroup.service.MuscleGroupService;

@RestController
@RequiredArgsConstructor  
public class MuscleGroupController {

    private final MuscleGroupService muscleGroupService;
}
