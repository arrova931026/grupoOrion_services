package mx.grupoorion.api.service;

import mx.grupoorion.api.dto.StatDto;
import mx.grupoorion.api.repository.StatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StatService {

    @Autowired
    private StatRepository statRepository;

    public List<StatDto> getStats() {
        return statRepository.findByActivoTrueOrderByOrdenAsc().stream()
                .map(s -> new StatDto(s.getId(), s.getNumero(), s.getSufijo(), s.getEtiqueta(), s.getOrden()))
                .toList();
    }
}
