package cl.duoc.empleados_service.mapper;

import cl.duoc.empleados_service.dto.EmpleadoDTO;
import cl.duoc.empleados_service.model.Empleado;
import org.springframework.stereotype.Component;

@Component
public class EmpleadoMapper {

    public EmpleadoDTO toDto(Empleado empleado) {

        EmpleadoDTO dto = new EmpleadoDTO();

        dto.setId(empleado.getId());
        dto.setNombre(empleado.getNombre());
        dto.setCargo(empleado.getCargo());
        dto.setSalario(empleado.getSalario());
        dto.setCorreo(empleado.getCorreo());

        return dto;
    }

    public Empleado toEntity(EmpleadoDTO dto) {

        Empleado empleado = new Empleado();

        empleado.setId(dto.getId());
        empleado.setNombre(dto.getNombre());
        empleado.setCargo(dto.getCargo());
        empleado.setSalario(dto.getSalario());
        empleado.setCorreo(dto.getCorreo());

        return empleado;
    }
}