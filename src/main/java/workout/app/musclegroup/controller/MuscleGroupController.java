package workout.app.musclegroup.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.musclegroup.model.dto.GetAllMuscleGroupDto;
import workout.app.musclegroup.service.MuscleGroupService;
import workout.app.shared.constant.EndpointPath;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequiredArgsConstructor  
public class MuscleGroupController {

    private final MuscleGroupService muscleGroupService;

    @GetMapping(EndpointPath.MuscleGroup.GETALL)
    public ResponseEntity<List<GetAllMuscleGroupDto>> getAll(@RequestParam(required = false) String bodyRegion) {
        return ResponseEntity.ok(muscleGroupService.getAllMuscleGroups(bodyRegion));
    }
}
