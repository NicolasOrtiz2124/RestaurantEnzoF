package cl.duoc.empleados_service.repository;

import cl.duoc.empleados_service.model.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
}