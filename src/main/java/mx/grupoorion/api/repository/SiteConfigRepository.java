package mx.grupoorion.api.repository;

import mx.grupoorion.api.entity.SiteConfig;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SiteConfigRepository extends JpaRepository<SiteConfig, Integer> {
    List<SiteConfig> findAllByOrderByOrdenAsc();
    Optional<SiteConfig> findByClave(String clave);
}
