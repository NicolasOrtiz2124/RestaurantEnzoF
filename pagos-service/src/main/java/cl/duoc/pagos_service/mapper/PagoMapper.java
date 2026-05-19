package cl.duoc.pagos_service.mapper;

import cl.duoc.pagos_service.dto.PagoDTO;
import cl.duoc.pagos_service.model.Pago;

public class PagoMapper {

    public static PagoDTO toDTO(Pago pago) {

        PagoDTO dto = new PagoDTO();

        dto.setId(pago.getId());
        dto.setMonto(pago.getMonto());
        dto.setMetodoPago(pago.getMetodoPago());
        dto.setEstado(pago.getEstado());
        dto.setPedidoId(pago.getPedidoId());

        return dto;
    }

    public static Pago toEntity(PagoDTO dto) {

        Pago pago = new Pago();

        pago.setId(dto.getId());
        pago.setMonto(dto.getMonto());
        pago.setMetodoPago(dto.getMetodoPago());
        pago.setEstado(dto.getEstado());
        pago.setPedidoId(dto.getPedidoId());

        return pago;
    }
}