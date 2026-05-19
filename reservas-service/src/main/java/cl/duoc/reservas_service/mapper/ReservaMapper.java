package cl.duoc.reservas_service.mapper;

import cl.duoc.reservas_service.dto.ReservaDTO;
import cl.duoc.reservas_service.model.Reserva;

public class ReservaMapper {

    public static ReservaDTO toDTO(Reserva reserva) {

        ReservaDTO dto = new ReservaDTO();

        dto.setId(reserva.getId());
        dto.setFecha(reserva.getFecha());
        dto.setHora(reserva.getHora());
        dto.setCantidadPersonas(reserva.getCantidadPersonas());
        dto.setClienteId(reserva.getClienteId());
        dto.setLocalId(reserva.getLocalId());

        return dto;
    }

    public static Reserva toEntity(ReservaDTO dto) {

        Reserva reserva = new Reserva();

        reserva.setId(dto.getId());
        reserva.setFecha(dto.getFecha());
        reserva.setHora(dto.getHora());
        reserva.setCantidadPersonas(dto.getCantidadPersonas());
        reserva.setClienteId(dto.getClienteId());
        reserva.setLocalId(dto.getLocalId());

        return reserva;
    }
}