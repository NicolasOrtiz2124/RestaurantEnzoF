//ACA ES DONDE PONEMOS LAS RESTRICCIONES PARA K NO ENTREN PEDIDSO VACIOS A LA BD

package cl.duoc.pedidos_service.Dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PedidoDto {
    @NotNull
    private Long id;

    @NotNull(message = "el ID de cliente no puede ser nulo ")
    private Long clienteId;  //en SERVICE me lanzaba error en estos comandos "getClienteId()"
                                // porque lo tenia en Long, pero al cambiarlo a String me dejó no se pq XD

    @NotNull(message = "El detalle del pedido tiene que ser obligatorrio ")
    private String detalle;

    @NotNull(message = "el total tiene que ser especificado ")
    private Double total;
    @NotNull
    private String estado;
}