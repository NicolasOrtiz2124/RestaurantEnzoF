package cl.duoc.envios_service.mapper;

import cl.duoc.envios_service.dto.EnvioDTO;
import cl.duoc.envios_service.model.Envio;
import org.springframework.stereotype.Component;

@Component
public class EnvioMapper {

    public EnvioDTO toDto(Envio envio) {

        EnvioDTO dto = new EnvioDTO();

        dto.setId(envio.getId());
        dto.setPedidoId(envio.getPedidoId());
        dto.setDireccion(envio.getDireccion());
        dto.setEstado(envio.getEstado());
        dto.setFechaEnvio(envio.getFechaEnvio());

        return dto;
    }

    public Envio toEntity(EnvioDTO dto) {

        Envio envio = new Envio();

        envio.setId(dto.getId());
        envio.setPedidoId(dto.getPedidoId());
        envio.setDireccion(dto.getDireccion());
        envio.setEstado(dto.getEstado());
        envio.setFechaEnvio(dto.getFechaEnvio());

        return envio;
    }
}