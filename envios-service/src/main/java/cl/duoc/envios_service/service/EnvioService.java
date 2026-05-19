package cl.duoc.envios_service.service;

import cl.duoc.envios_service.dto.EnvioDTO;

import cl.duoc.envios_service.feign.PedidoFeign;

import cl.duoc.envios_service.mapper.EnvioMapper;
import cl.duoc.envios_service.model.Envio;
import cl.duoc.envios_service.repository.EnvioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnvioService {

    @Autowired
    private EnvioRepository repository;

    @Autowired
    private EnvioMapper mapper;

    // =========================================
    // FEIGN → conexión con pedidos-service
    // =========================================
    @Autowired
    private PedidoFeign pedidoFeign;

    // =========================================
    // LISTAR
    // =========================================
    public List<EnvioDTO> listar() {

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    // =========================================
    // BUSCAR POR ID
    // =========================================
    public EnvioDTO buscarPorId(Long id) {

        Envio envio = repository.findById(id)
                .orElse(null);

        if (envio == null) {
            return null;
        }

        return mapper.toDto(envio);
    }

    // =========================================
    // GUARDAR ENVÍO
    // =========================================
    public EnvioDTO guardar(EnvioDTO dto) {

        // =====================================
        // VALIDAR QUE EL PEDIDO EXISTA
        // =====================================
        pedidoFeign.buscarPedido(dto.getPedidoId());

        Envio envio = mapper.toEntity(dto);

        envio.setEstado("EN_PREPARACION");

        envio = repository.save(envio);

        return mapper.toDto(envio);
    }

    // =========================================
    // ELIMINAR
    // =========================================
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}