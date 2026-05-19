package cl.duoc.pagos_service.service;

import cl.duoc.pagos_service.dto.PagoDTO;
import cl.duoc.pagos_service.feign.PedidoFeign;
import cl.duoc.pagos_service.mapper.PagoMapper;
import cl.duoc.pagos_service.model.Pago;
import cl.duoc.pagos_service.repository.PagoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PagoService {

    @Autowired
    private PagoRepository repository;

    // FEIGN
    @Autowired
    private PedidoFeign pedidoFeign;

    // =========================================
    // GUARDAR PAGO
    // =========================================
    public PagoDTO guardar(PagoDTO dto) {

        // VALIDAR QUE EL PEDIDO EXISTA
        pedidoFeign.buscarPedido(dto.getPedidoId());

        Pago pago = PagoMapper.toEntity(dto);

        pago.setEstado("PAGADO");

        pago = repository.save(pago);

        return PagoMapper.toDTO(pago);
    }

    // =========================================
    // LISTAR PAGOS
    // =========================================
    public List<Pago> listar() {
        return repository.findAll();
    }
}