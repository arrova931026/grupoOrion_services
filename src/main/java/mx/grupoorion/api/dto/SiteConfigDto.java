package mx.grupoorion.api.dto;

public record SiteConfigDto(
        Integer id,
        String clave,
        String valor,
        String claveCss,
        String tipo,
        String etiqueta,
        Integer orden
) {}
