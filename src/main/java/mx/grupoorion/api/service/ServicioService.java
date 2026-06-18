package mx.grupoorion.api.service;

import mx.grupoorion.api.dto.ServicioDto;
import mx.grupoorion.api.repository.ServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    public List<ServicioDto> getServicios() {
        return servicioRepository.findByActivoTrueOrderByOrdenAsc().stream()
                .map(s -> new ServicioDto(s.getId(), s.getTitulo(), s.getDescripcion(),
                        s.getColor(), s.getSvgContent(), s.getOrden()))
                .toList();
    }
}
