package mx.grupoorion.api.repository;

import mx.grupoorion.api.entity.Miembro;
import mx.grupoorion.api.repository.projection.MiembroDespachoResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MiembroRepository extends JpaRepository<Miembro, Integer> {

    /** Invoca el stored procedure miembros_despacho() definido en schema.sql */
    @Query(value = "SELECT * FROM miembros_despacho()", nativeQuery = true)
    List<MiembroDespachoResult> getMiembrosDespacho();
}
