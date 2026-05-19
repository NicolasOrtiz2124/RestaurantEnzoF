package cl.duoc.inventario_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "productos-service")
public interface ProductoFeign {

    @GetMapping("/productos/{id}")
    Object buscarProducto(@PathVariable Long id);

}