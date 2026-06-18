package mx.grupoorion.api.repository;

import mx.grupoorion.api.entity.UbicacionInfo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UbicacionRepository extends JpaRepository<UbicacionInfo, Integer> {
    Optional<UbicacionInfo> findFirstByActivoTrue();
}
