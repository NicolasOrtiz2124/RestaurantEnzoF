package cl.duoc.reservas_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "clientes-service")
public interface ClienteFeign {

    @GetMapping("/api/v1/clientes/{id}")
    Object buscarCliente(@PathVariable Long id);

}