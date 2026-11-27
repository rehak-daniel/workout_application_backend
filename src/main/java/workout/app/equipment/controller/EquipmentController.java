package workout.app.equipment.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.equipment.service.EquipmentService;

@RestController 
@RequiredArgsConstructor 
public class EquipmentController {

    private final EquipmentService equipmentService;
    
}
