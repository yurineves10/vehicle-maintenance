package vehiclemaintenance.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import vehiclemaintenance.dto.MaintenanceRequestDTO;
import vehiclemaintenance.dto.MaintenanceResponseDTO;
import vehiclemaintenance.entity.Maintenance;
import vehiclemaintenance.entity.Vehicle;
import vehiclemaintenance.repository.MaintenanceRepository;
import vehiclemaintenance.repository.VehicleRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceService {

    private final MaintenanceRepository maintenanceRepository;
    private final VehicleRepository vehicleRepository;

    public MaintenanceResponseDTO create(MaintenanceRequestDTO dto) {
        Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado: " + dto.getVehicleId()));

        Maintenance maintenance = Maintenance.builder()
                .type(dto.getType())
                .description(dto.getDescription())
                .performedAt(dto.getPerformedAt())
                .nextDueDate(dto.getNextDueDate())
                .nextDueMileage(dto.getNextDueMileage())
                .cost(dto.getCost())
                .mileageAtService(dto.getMileageAtService())
                .status(dto.getStatus())
                .vehicle(vehicle)
                .createdAt(LocalDateTime.now())
                .build();

        return toResponse(maintenanceRepository.save(maintenance));
    }

    public List<MaintenanceResponseDTO> findAll() {
        return maintenanceRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MaintenanceResponseDTO> findByVehicle(Long vehicleId) {
        return maintenanceRepository.findByVehicleId(vehicleId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public MaintenanceResponseDTO findById(Long id) {
        return toResponse(maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Manutenção não encontrada: " + id)));
    }

    public MaintenanceResponseDTO update(Long id, MaintenanceRequestDTO dto) {
        Maintenance maintenance = maintenanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Manutenção não encontrada: " + id));

        maintenance.setType(dto.getType());
        maintenance.setDescription(dto.getDescription());
        maintenance.setPerformedAt(dto.getPerformedAt());
        maintenance.setNextDueDate(dto.getNextDueDate());
        maintenance.setNextDueMileage(dto.getNextDueMileage());
        maintenance.setCost(dto.getCost());
        maintenance.setMileageAtService(dto.getMileageAtService());
        maintenance.setStatus(dto.getStatus());

        return toResponse(maintenanceRepository.save(maintenance));
    }

    public void delete(Long id) {
        if (!maintenanceRepository.existsById(id)) {
            throw new RuntimeException("Manutenção não encontrada: " + id);
        }
        maintenanceRepository.deleteById(id);
    }

    private MaintenanceResponseDTO toResponse(Maintenance m) {
        return MaintenanceResponseDTO.builder()
                .id(m.getId())
                .type(m.getType())
                .description(m.getDescription())
                .performedAt(m.getPerformedAt())
                .nextDueDate(m.getNextDueDate())
                .nextDueMileage(m.getNextDueMileage())
                .cost(m.getCost())
                .mileageAtService(m.getMileageAtService())
                .status(m.getStatus())
                .createdAt(m.getCreatedAt())
                .vehicleId(m.getVehicle().getId())
                .build();
    }
}