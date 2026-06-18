package mx.grupoorion.api.controller;

import mx.grupoorion.api.dto.MiembroDto;
import mx.grupoorion.api.service.MiembroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/miembros")
public class MiembroController {

    @Autowired
    private MiembroService miembroService;

    @GetMapping
    public List<MiembroDto> getMiembros() {
        return miembroService.getMiembros();
    }
}
