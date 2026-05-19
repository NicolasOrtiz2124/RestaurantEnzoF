package cl.duoc.empleados_service.service;

import cl.duoc.empleados_service.dto.EmpleadoDTO;
import cl.duoc.empleados_service.mapper.EmpleadoMapper;
import cl.duoc.empleados_service.model.Empleado;
import cl.duoc.empleados_service.repository.EmpleadoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmpleadoService {

    private final EmpleadoRepository repository;
    private final EmpleadoMapper mapper;

    public EmpleadoService(EmpleadoRepository repository,
                           EmpleadoMapper mapper) {

        this.repository = repository;
        this.mapper = mapper;
    }

    public List<EmpleadoDTO> listar() {

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    public EmpleadoDTO buscarPorId(Long id) {

        Empleado empleado = repository.findById(id).orElse(null);

        if (empleado == null) {
            return null;
        }

        return mapper.toDto(empleado);
    }

    public EmpleadoDTO guardar(EmpleadoDTO dto) {

        Empleado empleado = mapper.toEntity(dto);

        empleado = repository.save(empleado);

        return mapper.toDto(empleado);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}