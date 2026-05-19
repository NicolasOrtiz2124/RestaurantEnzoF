package cl.duoc.reservas_service.service;

import cl.duoc.reservas_service.dto.ReservaDTO;

import cl.duoc.reservas_service.feign.ClienteFeign;
import cl.duoc.reservas_service.feign.LocalFeign;

import cl.duoc.reservas_service.mapper.ReservaMapper;
import cl.duoc.reservas_service.model.Reserva;
import cl.duoc.reservas_service.repository.ReservaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaService {

    @Autowired
    private ReservaRepository repository;

    // =====================================
    // FEIGN → clientes-service
    // =====================================
    @Autowired
    private ClienteFeign clienteFeign;

    // =====================================
    // FEIGN → locales-service
    // =====================================
    @Autowired
    private LocalFeign localFeign;

    // =====================================
    // GUARDAR RESERVA
    // =====================================
    public ReservaDTO guardar(ReservaDTO dto) {

        // VALIDAR CLIENTE
        clienteFeign.buscarCliente(dto.getClienteId());

        // VALIDAR LOCAL
        localFeign.buscarLocal(dto.getLocalId());

        Reserva reserva = ReservaMapper.toEntity(dto);

        reserva = repository.save(reserva);

        return ReservaMapper.toDTO(reserva);
    }

    // =====================================
    // LISTAR
    // =====================================
    public List<Reserva> listar() {
        return repository.findAll();
    }
}