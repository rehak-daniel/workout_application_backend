package workout.app.workoutmap.workoutsession.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
import workout.app.workoutmap.workoutsession.service.WorkoutSessionService;
import workout.app.workoutmap.workoutsession.model.dto.StartWorkoutSessionRequestDto;
import workout.app.workoutmap.workoutsession.model.dto.SwitchEnvironmentRequestDto;
import workout.app.workoutmap.workoutsession.model.dto.SwitchEnvironmentResponseDto;
import workout.app.workoutmap.workoutsession.model.dto.WorkoutSessionResponseDto;

@RestController 
@RequiredArgsConstructor 
public class WorkoutSessionController {
    
    private final WorkoutSessionService workoutSessionService;

    @GetMapping(EndpointPath.WorkoutSession.BASE)
    public ResponseEntity<List<WorkoutSessionResponseDto>> getAll(@RequestParam Long userId) {
        return ResponseEntity.ok(workoutSessionService.getWorkoutSessions(userId));
    }

    @GetMapping(EndpointPath.WorkoutSession.BY_ID)
    public ResponseEntity<WorkoutSessionResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(workoutSessionService.getById(id));
    }

    @PostMapping(EndpointPath.WorkoutSession.BASE)
    public ResponseEntity<WorkoutSessionResponseDto> start(
        @Valid @RequestBody StartWorkoutSessionRequestDto request
    ) {
        WorkoutSessionResponseDto created = workoutSessionService.startSession(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PostMapping(EndpointPath.WorkoutSession.SWITCH_ENVIRONMENT)
    public ResponseEntity<SwitchEnvironmentResponseDto> switchEnvironment(
        @PathVariable Long id,
        @Valid @RequestBody SwitchEnvironmentRequestDto request
    ) {
        return ResponseEntity.ok(workoutSessionService.switchEnvironment(id, request));
    }

    @PatchMapping(EndpointPath.WorkoutSession.COMPLETE)
    public ResponseEntity<WorkoutSessionResponseDto> complete(@PathVariable Long id) {
        return ResponseEntity.ok(workoutSessionService.completeSession(id));
    }
}
