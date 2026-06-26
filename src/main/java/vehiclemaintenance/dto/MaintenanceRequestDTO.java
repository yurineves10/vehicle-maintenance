package vehiclemaintenance.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vehiclemaintenance.entity.Maintenance;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
public class MaintenanceRequestDTO {


    @NotBlank(message = "Tipo é obrigatório")
    private String type;

    private String description;

    @NotNull(message = "Data de realização é obrigatória")
    private LocalDate performedAt;

    private LocalDate nextDueDate;
    private Integer nextDueMileage;
    private BigDecimal cost;
    private Integer mileageAtService;


    @NotNull(message = "Status é obrigatório")
    private Maintenance.Status status;

    @NotNull(message = "Veículo é obrigatório")
    private Long vehicleId;

}