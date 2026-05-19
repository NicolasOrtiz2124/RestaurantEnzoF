package cl.duoc.envios_service.feign;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pedidos-service")
public interface PedidoFeign {

    @GetMapping("/api/pedidos/{id}")
    Object buscarPedido(@PathVariable Long id);

}