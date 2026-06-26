package vehiclemaintenance.dto;

import lombok.Builder;
import lombok.Data;
import vehiclemaintenance.entity.Maintenance;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class MaintenanceResponseDTO {
    private Long id;
    private String type;
    private String description;
    private LocalDate performedAt;
    private LocalDate nextDueDate;
    private Integer nextDueMileage;
    private BigDecimal cost;
    private Integer mileageAtService;
    private Maintenance.Status status;
    private LocalDateTime createdAt;
    private Long vehicleId;

}