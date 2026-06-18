package mx.grupoorion.api.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "miembro_info_cards")
public class MiembroInfoCard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "miembro_id", nullable = false)
    private Integer miembroId;

    @Column(nullable = false, length = 20)
    private String icono;

    @Column(nullable = false, length = 100)
    private String label;

    @Column(nullable = false, length = 200)
    private String valor;

    @Column(length = 300)
    private String detalle;

    @Column(nullable = false)
    private Integer orden = 0;
}
