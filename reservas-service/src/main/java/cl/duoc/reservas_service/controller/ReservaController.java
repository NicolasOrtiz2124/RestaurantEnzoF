package cl.duoc.reservas_service.controller;

import cl.duoc.reservas_service.dto.ReservaDTO;
import cl.duoc.reservas_service.model.Reserva;
import cl.duoc.reservas_service.service.ReservaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @PostMapping
    public ReservaDTO guardar(@RequestBody ReservaDTO dto) {
        return service.guardar(dto);
    }

    @GetMapping
    public List<Reserva> listar() {
        return service.listar();
    }
}