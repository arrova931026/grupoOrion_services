package mx.grupoorion.api.dto;

import java.util.List;

public record MiembroDto(
        Integer id,
        String nombre,
        String cargo,
        String fotoUrl,
        String tagline,
        String cita,
        String citaAutor,
        List<InfoCardDto> infoCards,
        Integer orden
) {}
