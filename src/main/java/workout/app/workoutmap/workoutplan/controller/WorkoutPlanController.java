package workout.app.workoutmap.workoutplan.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import workout.app.shared.constant.EndpointPath;
import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.workoutmap.workoutplan.model.dto.CreateWorkoutPlanRequestDto;
import workout.app.workoutmap.workoutplan.model.dto.UpdateWorkoutPlanRequestDto;
import workout.app.workoutmap.workoutplan.model.dto.WorkoutPlanResponseDto;
import workout.app.workoutmap.workoutplan.service.WorkoutPlanService;

@RestController 
@RequiredArgsConstructor 
public class WorkoutPlanController {

    private final WorkoutPlanService workoutPlanService;
        @GetMapping(EndpointPath.WorkoutPlan.BASE)
    public ResponseEntity<List<WorkoutPlanResponseDto>> getAll(
        @RequestParam Long userId,
        @RequestParam(required = false) Boolean template,
        @RequestParam(required = false) WorkoutEnvironment environment
    ) {
        return ResponseEntity.ok(workoutPlanService.getWorkoutPlans(userId, template, environment));
    }

    @GetMapping(EndpointPath.WorkoutPlan.BY_ID)
    public ResponseEntity<WorkoutPlanResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(workoutPlanService.getById(id));
    }

    @PostMapping(EndpointPath.WorkoutPlan.BASE)
    public ResponseEntity<WorkoutPlanResponseDto> create(
        @Valid @RequestBody CreateWorkoutPlanRequestDto request
    ) {
        WorkoutPlanResponseDto created = workoutPlanService.createWorkoutPlan(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping(EndpointPath.WorkoutPlan.BY_ID)
    public ResponseEntity<WorkoutPlanResponseDto> update(
        @PathVariable Long id,
        @Valid @RequestBody UpdateWorkoutPlanRequestDto request
    ) {
        return ResponseEntity.ok(workoutPlanService.updateWorkoutPlan(id, request));
    }

    @DeleteMapping(EndpointPath.WorkoutPlan.BY_ID)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        workoutPlanService.deleteWorkoutPlan(id);
        return ResponseEntity.noContent().build();
    }
}
