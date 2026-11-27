package workout.app.equipment.service;

import workout.app.equipment.model.domain.Equipment;
import workout.app.equipment.model.dto.GetAllEquipmentDto;
import workout.app.equipment.repository.EquipmentRepository;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
@Transactional(readOnly = true) 
public class EquipmentService {
    
    private final EquipmentRepository equipmentRepository;

    public List<GetAllEquipmentDto> getAllEquipment() {
        return equipmentRepository.findAllByOrderByNameAsc()
            .stream()
            .map(this::mapEquipmentEntityToDto)
            .toList();
    }

    private GetAllEquipmentDto mapEquipmentEntityToDto(Equipment equipment) {
        return new GetAllEquipmentDto(
            equipment.getId(),
            equipment.getCode(),
            equipment.getName()
        );
    }
}
