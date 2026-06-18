package mx.grupoorion.api.dto;

import java.time.LocalDate;

public record BlogPostDto(
        Integer id,
        String emoji,
        String tag,
        LocalDate fecha,
        String titulo,
        String extracto,
        Integer orden
) {}
