package vehiclemaintenance.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import vehiclemaintenance.entity.Alert;
import vehiclemaintenance.entity.Maintenance;
import vehiclemaintenance.repository.AlertRepository;
import vehiclemaintenance.repository.MaintenanceRepository;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class AlertScheduler {

    private final MaintenanceRepository maintenanceRepository;
    private final AlertRepository alertRepository;

    @Scheduled(fixedRate = 60000) // roda a cada 1 minuto
    public void checkMaintenanceAlerts() {
        log.info("Verificando alertas de manutenção...");

        List<Maintenance> maintenances = maintenanceRepository.findAll();
        LocalDate today = LocalDate.now();

        for (Maintenance maintenance : maintenances) {
            checkDateAlert(maintenance, today);
            checkOverdueAlert(maintenance, today);
        }

        log.info("Verificação de alertas concluída.");
    }

    private void checkDateAlert(Maintenance maintenance, LocalDate today) {
        if (maintenance.getNextDueDate() == null) return;

        boolean isDueSoon = !maintenance.getNextDueDate().isAfter(today.plusDays(7));
        boolean alreadyExists = alertRepository.existsByMaintenanceIdAndType(
                maintenance.getId(), Alert.AlertType.DATE_DUE);

        if (isDueSoon && !alreadyExists) {
            Alert alert = Alert.builder()
                    .type(Alert.AlertType.DATE_DUE)
                    .message("Manutenção '" + maintenance.getType() +
                            "' vence em " + maintenance.getNextDueDate())
                    .isRead(false)
                    .maintenance(maintenance)
                    .build();
            alertRepository.save(alert);
            log.info("Alerta DATE_DUE criado para manutenção id={}", maintenance.getId());
        }
    }

    private void checkOverdueAlert(Maintenance maintenance, LocalDate today) {
        if (maintenance.getNextDueDate() == null) return;

        boolean isOverdue = maintenance.getNextDueDate().isBefore(today);
        boolean alreadyExists = alertRepository.existsByMaintenanceIdAndType(
                maintenance.getId(), Alert.AlertType.OVERDUE);

        if (isOverdue && !alreadyExists) {
            Alert alert = Alert.builder()
                    .type(Alert.AlertType.OVERDUE)
                    .message("Manutenção '" + maintenance.getType() +
                            "' está vencida desde " + maintenance.getNextDueDate())
                    .isRead(false)
                    .maintenance(maintenance)
                    .build();
            alertRepository.save(alert);
            log.info("Alerta OVERDUE criado para manutenção id={}", maintenance.getId());
        }
    }
}