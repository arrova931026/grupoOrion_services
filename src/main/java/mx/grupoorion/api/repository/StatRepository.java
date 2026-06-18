package mx.grupoorion.api.repository;

import mx.grupoorion.api.entity.Stat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StatRepository extends JpaRepository<Stat, Integer> {
    List<Stat> findByActivoTrueOrderByOrdenAsc();
}
