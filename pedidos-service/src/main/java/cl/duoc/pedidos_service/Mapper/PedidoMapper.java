package cl.duoc.pedidos_service.Mapper;



import cl.duoc.pedidos_service.Dto.PedidoDto;
import cl.duoc.pedidos_service.Model.Pedido;
import org.springframework.stereotype.Component;

@Component
public class PedidoMapper {

    public PedidoDto toDto(Pedido pedido){
        return new PedidoDto(
                pedido.getId(),
                pedido.getClienteId(),
                pedido.getDetalle(),
                pedido.getTotal(),
                pedido.getEstado()
        );
    }

    public Pedido toEntity(PedidoDto dto){
        Pedido pedido = new Pedido();

        pedido.setId(dto.getId());
        pedido.setClienteId(dto.getClienteId());
        pedido.setDetalle(dto.getDetalle());
        pedido.setTotal(dto.getTotal());
        pedido.setEstado(dto.getEstado());

        return pedido;
    }
}