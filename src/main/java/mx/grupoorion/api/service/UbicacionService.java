package mx.grupoorion.api.service;

import mx.grupoorion.api.dto.UbicacionDto;
import mx.grupoorion.api.repository.UbicacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UbicacionService {

    @Autowired
    private UbicacionRepository ubicacionRepository;

    public UbicacionDto getUbicacion() {
        var u = ubicacionRepository.findFirstByActivoTrue()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ubicación no configurada"));
        return new UbicacionDto(u.getId(), u.getCalle(), u.getColonia(), u.getCp(),
                u.getCiudad(), u.getEstado(), u.getHorarioSemana(), u.getHorarioSabado(),
                u.getTelefono(), u.getEmail(), u.getMapsUrl(), u.getMapsEmbedUrl());
    }
}
