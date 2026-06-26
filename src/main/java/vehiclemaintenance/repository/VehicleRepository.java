package vehiclemaintenance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vehiclemaintenance.entity.Vehicle;
import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    Optional<Vehicle> findByPlate(String plate);
    List<Vehicle> findByUserId(Long userId);
    boolean existsByPlate(String plate);
}
