package mx.grupoorion.api.dto;

public record UbicacionDto(
        Integer id,
        String calle,
        String colonia,
        String cp,
        String ciudad,
        String estado,
        String horarioSemana,
        String horarioSabado,
        String telefono,
        String email,
        String mapsUrl,
        String mapsEmbedUrl
) {}
