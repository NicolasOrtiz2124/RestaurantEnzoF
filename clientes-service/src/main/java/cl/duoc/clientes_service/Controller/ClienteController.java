package cl.duoc.clientes_service.Controller;

import cl.duoc.clientes_service.Dto.ClienteDTO;
import cl.duoc.clientes_service.Model.Cliente;
import cl.duoc.clientes_service.Service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// @RestController → indica que es una API REST
@RestController

// URL base
@RequestMapping("/api/v1/clientes")
public class ClienteController {

    // Inyecta el service
    @Autowired
    private ClienteService service;

    // GET → listar clientes
    @GetMapping
    public List<ClienteDTO> listar() {
        return service.listar();
    }

    // GET por ID
    @GetMapping("/{id}")
    public ClienteDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    // POST → crear cliente
    @PostMapping
    public Cliente guardar(@RequestBody Cliente cliente) {
        return service.guardar(cliente);
    }

    // DELETE → eliminar cliente
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}