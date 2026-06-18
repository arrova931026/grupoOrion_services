package mx.grupoorion.api.repository;

import mx.grupoorion.api.entity.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {
    List<Servicio> findByActivoTrueOrderByOrdenAsc();
}
