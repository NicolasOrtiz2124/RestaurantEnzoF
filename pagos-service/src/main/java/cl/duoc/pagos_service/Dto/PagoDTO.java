package cl.duoc.pagos_service.dto;

import lombok.Data;

@Data
public class PagoDTO {

    private Long id;

    private Double monto;

    private String metodoPago;

    private String estado;

    private Long pedidoId;
}