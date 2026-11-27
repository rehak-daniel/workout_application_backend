package workout.app.equipment.service;

import workout.app.equipment.repository.EquipmentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
@Transactional(readOnly = true) 
public class EquipmentService {
    
    private final EquipmentRepository equipmentRepository;


}
