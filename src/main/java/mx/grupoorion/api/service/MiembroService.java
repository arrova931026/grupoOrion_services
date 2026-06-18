package mx.grupoorion.api.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import mx.grupoorion.api.dto.InfoCardDto;
import mx.grupoorion.api.dto.MiembroDto;
import mx.grupoorion.api.repository.MiembroRepository;
import mx.grupoorion.api.repository.projection.MiembroDespachoResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MiembroService {

    @Autowired
    private MiembroRepository miembroRepository;

    @Autowired
    private ObjectMapper objectMapper;

    public List<MiembroDto> getMiembros() {
        return miembroRepository.getMiembrosDespacho().stream()
                .map(this::toDto)
                .toList();
    }

    private MiembroDto toDto(MiembroDespachoResult r) {
        return new MiembroDto(
                r.getId(),
                r.getNombre(),
                r.getCargo(),
                r.getFotoUrl(),
                r.getTagline(),
                r.getCita(),
                r.getCitaAutor(),
                parseInfoCards(r.getInfoCards()),
                r.getOrden()
        );
    }

    private List<InfoCardDto> parseInfoCards(String json) {
        try {
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            return List.of();
        }
    }
}
