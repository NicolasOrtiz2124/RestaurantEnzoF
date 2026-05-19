package cl.duoc.inventario_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "locales-service")
public interface LocalFeign {

    @GetMapping("/locales/{id}")
    Object buscarLocal(@PathVariable Long id);

}