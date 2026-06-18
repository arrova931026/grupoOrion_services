package mx.grupoorion.api.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "miembros")
public class Miembro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 200)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String cargo;

    @Column(name = "foto_url", nullable = false, length = 500)
    private String fotoUrl;

    @Column(length = 300)
    private String tagline;

    @Column(columnDefinition = "TEXT")
    private String cita;

    @Column(name = "cita_autor", length = 200)
    private String citaAutor;

    @Column(nullable = false)
    private Integer orden = 0;

    @Column(nullable = false)
    private Boolean activo = true;
}
