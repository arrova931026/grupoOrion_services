package mx.grupoorion.api.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "ubicacion")
public class UbicacionInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 200)
    private String calle;

    @Column(length = 100)
    private String colonia;

    @Column(length = 10)
    private String cp;

    @Column(length = 100)
    private String ciudad;

    @Column(length = 100)
    private String estado;

    @Column(name = "horario_semana", length = 100)
    private String horarioSemana;

    @Column(name = "horario_sabado", length = 100)
    private String horarioSabado;

    @Column(length = 30)
    private String telefono;

    @Column(length = 100)
    private String email;

    @Column(name = "maps_url", length = 500)
    private String mapsUrl;

    @Column(name = "maps_embed_url", columnDefinition = "TEXT")
    private String mapsEmbedUrl;

    @Column(nullable = false)
    private Boolean activo = true;
}
