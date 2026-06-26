package vehiclemaintenance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vehiclemaintenance.entity.Alert;

import java.util.List;

@Repository
public interface AlertRepository extends JpaRepository<Alert, Long> {
    boolean existsByMaintenanceIdAndType(Long maintenanceId, Alert.AlertType type);
    List<Alert> findByIsReadFalse();
}