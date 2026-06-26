package vehiclemaintenance.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vehiclemaintenance.entity.Alert;
import vehiclemaintenance.repository.AlertRepository;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController {

    private final AlertRepository alertRepository;

    @GetMapping
    public ResponseEntity<List<Alert>> findAll() {
        return ResponseEntity.ok(alertRepository.findAll());
    }

    @GetMapping("/unread")
    public ResponseEntity<List<Alert>> findUnread() {
        return ResponseEntity.ok(alertRepository.findByIsReadFalse());
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable Long id) {
        alertRepository.findById(id).ifPresent(alert -> {
            alert.setIsRead(true);
            alertRepository.save(alert);
        });
        return ResponseEntity.noContent().build();
    }
}