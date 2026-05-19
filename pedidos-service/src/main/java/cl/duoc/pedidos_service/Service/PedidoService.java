package cl.duoc.pedidos_service.Service;

// DTOs
import cl.duoc.pedidos_service.Dto.PedidoDto;

// FEIGN
import cl.duoc.pedidos_service.Feign.PedidoFeign;

// MODELOS
import cl.duoc.pedidos_service.Model.Pedido;

// REPOSITORY
import cl.duoc.pedidos_service.Repository.PedidoRepository;

// SPRING
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    // =========================================
    // FEIGN → conexión con clientes-service
    // =========================================
    @Autowired
    private PedidoFeign pedidoFeign;

    // =========================================
    // LISTAR TODOS
    // =========================================
    public List<Pedido> obtenerTodos() {

        return pedidoRepository.findAll().stream()
                .map(p -> new Pedido(
                        p.getId(),
                        p.getClienteId(),
                        p.getDetalle(),
                        p.getTotal(),
                        p.getEstado()
                ))
                .collect(Collectors.toList());
    }

    // =========================================
    // GUARDAR PEDIDO
    // =========================================
    public PedidoDto guardar(PedidoDto dto){

        // =========================================
        // FEIGN
        // Validar que el cliente exista
        // =========================================
        pedidoFeign.buscarClientePorId(dto.getClienteId());

        Pedido pedido = new Pedido();

        pedido.setClienteId(dto.getClienteId());
        pedido.setDetalle(dto.getDetalle());
        pedido.setTotal(dto.getTotal());
        pedido.setEstado("PENDIENTE");

        pedido = pedidoRepository.save(pedido);

        return new PedidoDto(
                pedido.getId(),
                pedido.getClienteId(),
                pedido.getDetalle(),
                pedido.getTotal(),
                pedido.getEstado()
        );
    }

    // =========================================
    // BUSCAR POR ID
    // =========================================
    public PedidoDto buscarPorId(Long id) {

        Pedido p = pedidoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Pedido no encontrado"));

        return new PedidoDto(
                p.getId(),
                p.getClienteId(),
                p.getDetalle(),
                p.getTotal(),
                p.getEstado()
        );
    }
}