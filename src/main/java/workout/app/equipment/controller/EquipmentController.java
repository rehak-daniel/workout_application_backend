package workout.app.equipment.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.equipment.service.EquipmentService;
import workout.app.equipment.model.dto.GetAllEquipmentDto;
import org.springframework.web.bind.annotation.GetMapping;
import workout.app.shared.constant.EndpointPath;


@RestController 
@RequiredArgsConstructor 
public class EquipmentController {

    private final EquipmentService equipmentService;
    
    @GetMapping(EndpointPath.Equipment.GETALL)
    public ResponseEntity<List<GetAllEquipmentDto>> getAll() {
        return ResponseEntity.ok(equipmentService.getAllEquipment());
    }
}
