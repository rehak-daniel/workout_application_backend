package workout.app.workoutmap.workoutset.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;    
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import workout.app.shared.constant.EndpointPath;
import workout.app.workoutmap.workoutset.service.WorkoutSetService;
import workout.app.workoutmap.workoutset.model.dto.WorkoutSetResponseDto;
import workout.app.workoutmap.workoutset.model.dto.LogWorkoutSetRequestDto;
import workout.app.workoutmap.workoutset.model.dto.UpdateWorkoutSetRequestDto;

@RestController
@RequiredArgsConstructor 
public class WorkoutSetController {

    private final WorkoutSetService workoutSetService;

    @PostMapping(EndpointPath.WorkoutSession.SETS)
    public ResponseEntity<WorkoutSetResponseDto> logSet(
        @PathVariable Long id,
        @Valid @RequestBody LogWorkoutSetRequestDto request
    ) {
        WorkoutSetResponseDto created = workoutSetService.logSet(id, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PatchMapping(EndpointPath.WorkoutSet.BY_ID)
    public ResponseEntity<WorkoutSetResponseDto> updateSet(
        @PathVariable Long setId,
        @Valid @RequestBody UpdateWorkoutSetRequestDto request
    ) {
        return ResponseEntity.ok(workoutSetService.updateSet(setId, request));
    }

    @DeleteMapping(EndpointPath.WorkoutSet.BY_ID)
    public ResponseEntity<Void> deleteSet(@PathVariable Long setId) {
        workoutSetService.deleteSet(setId);
        return ResponseEntity.noContent().build();
    }
}
