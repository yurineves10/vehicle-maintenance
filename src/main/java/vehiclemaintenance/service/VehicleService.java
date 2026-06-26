package vehiclemaintenance.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import vehiclemaintenance.dto.VehicleRequestDTO;
import vehiclemaintenance.dto.VehicleResponseDTO;
import vehiclemaintenance.entity.Vehicle;
import vehiclemaintenance.repository.VehicleRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    @CacheEvict(value = "vehicles", allEntries = true)
    public VehicleResponseDTO create(VehicleRequestDTO dto) {
        if (vehicleRepository.existsByPlate(dto.getPlate())) {
            throw new RuntimeException("Placa já cadastrada: " + dto.getPlate());
        }
        Vehicle vehicle = Vehicle.builder()
                .plate(dto.getPlate())
                .brand(dto.getBrand())
                .model(dto.getModel())
                .year(dto.getYear())
                .currentMileage(dto.getCurrentMileage())
                .createdAt(LocalDateTime.now())
                .build();
        return toResponse(vehicleRepository.save(vehicle));
    }

    @Cacheable("vehicles")
    public List<VehicleResponseDTO> findAll() {
        return vehicleRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Cacheable(value = "vehicles", key = "#id")
    public VehicleResponseDTO findById(Long id) {
        return toResponse(vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado: " + id)));
    }

    @CacheEvict(value = "vehicles", allEntries = true)
    public VehicleResponseDTO update(Long id, VehicleRequestDTO dto) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado: " + id));
        vehicle.setPlate(dto.getPlate());
        vehicle.setBrand(dto.getBrand());
        vehicle.setModel(dto.getModel());
        vehicle.setYear(dto.getYear());
        vehicle.setCurrentMileage(dto.getCurrentMileage());
        return toResponse(vehicleRepository.save(vehicle));
    }

    @CacheEvict(value = "vehicles", allEntries = true)
    public void delete(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("Veículo não encontrado: " + id);
        }
        vehicleRepository.deleteById(id);
    }

    private VehicleResponseDTO toResponse(Vehicle v) {
        return VehicleResponseDTO.builder()
                .id(v.getId())
                .plate(v.getPlate())
                .brand(v.getBrand())
                .model(v.getModel())
                .year(v.getYear())
                .currentMileage(v.getCurrentMileage())
                .createdAt(v.getCreatedAt())
                .build();
    }
}