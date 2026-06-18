package mx.grupoorion.api.service;

import mx.grupoorion.api.dto.SiteConfigDto;
import mx.grupoorion.api.dto.SiteConfigUpdateRequest;
import mx.grupoorion.api.repository.SiteConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SiteConfigService {

    @Autowired
    private SiteConfigRepository siteConfigRepository;

    public List<SiteConfigDto> getAll() {
        return siteConfigRepository.findAllByOrderByOrdenAsc().stream()
                .map(sc -> new SiteConfigDto(sc.getId(), sc.getClave(), sc.getValor(),
                        sc.getClaveCss(), sc.getTipo(), sc.getEtiqueta(), sc.getOrden()))
                .toList();
    }

    @Transactional
    public List<SiteConfigDto> updateAll(List<SiteConfigUpdateRequest> updates) {
        updates.forEach(u ->
            siteConfigRepository.findByClave(u.clave()).ifPresent(config -> {
                config.setValor(u.valor());
                siteConfigRepository.save(config);
            })
        );
        return getAll();
    }
}
