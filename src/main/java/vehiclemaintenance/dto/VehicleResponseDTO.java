package vehiclemaintenance.dto;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class VehicleResponseDTO {
    private long  id;
    private String plate;
    private String model;
    private String brand;
    private Integer year;
    private Integer currentMileage;
    private LocalDateTime createdAt;
}
