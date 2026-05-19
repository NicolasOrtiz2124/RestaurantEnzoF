package cl.duoc.clientes_service.Service;

import cl.duoc.clientes_service.Dto.ClienteDTO;
import cl.duoc.clientes_service.Mapper.ClienteMapper;
import cl.duoc.clientes_service.Model.Cliente;
import cl.duoc.clientes_service.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

// @Service → lógica del negocio
@Service
public class ClienteService {

    // Inyecta el repository (conexión a BD)
    @Autowired
    private ClienteRepository repo;

    // Inyecta el mapper
    @Autowired
    private ClienteMapper mapper;

    // LISTAR clientes
    public List<ClienteDTO> listar() {
        return repo.findAll() // trae todos desde BD
                .stream() // convierte a stream
                .map(mapper::toDTO) // convierte a DTO
                .toList();
    }

    // BUSCAR cliente por ID
    public ClienteDTO buscar(Long id) {
        return mapper.toDTO(
                repo.findById(id).orElse(null)
        );
    }

    // GUARDAR cliente
    public Cliente guardar(Cliente cliente) {
        return repo.save(cliente);
    }

    // ELIMINAR cliente
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}