package cl.duoc.productos_service.Repository;

import cl.duoc.productos_service.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository entrega CRUD automático
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}