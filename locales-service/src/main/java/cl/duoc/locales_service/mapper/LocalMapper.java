package cl.duoc.locales_service.mapper;

import cl.duoc.locales_service.dto.LocalDTO;
import cl.duoc.locales_service.model.Local;
import org.springframework.stereotype.Component;

@Component
public class LocalMapper {
    public Local toEntity(LocalDTO dto) {

        Local local = new Local();

        local.setNombre(dto.getNombre());
        local.setDireccion(dto.getDireccion());
        local.setComuna(dto.getComuna());
        local.setHorario(dto.getHorario());
        local.setActivo(dto.getActivo());

        return local;
    }

    public LocalDTO toDTO(Local local) {

        LocalDTO dto = new LocalDTO();

        dto.setNombre(local.getNombre());
        dto.setDireccion(local.getDireccion());
        dto.setComuna(local.getComuna());
        dto.setHorario(local.getHorario());
        dto.setActivo(local.getActivo());

        return dto;
    }
}
