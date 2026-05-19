package cl.duoc.clientes_service.Mapper;

import cl.duoc.clientes_service.Dto.ClienteDTO;
import cl.duoc.clientes_service.Model.Cliente;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDTO toDTO(Cliente cliente) {

        if (cliente == null) return null;

        // Usamos el constructor de Lombok
        return new ClienteDTO(
                cliente.getId(),
                cliente.getNombre(),
                cliente.getEmail()
        );
    }
}