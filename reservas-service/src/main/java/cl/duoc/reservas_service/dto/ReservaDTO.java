package cl.duoc.reservas_service.dto;

import lombok.Data;

@Data
public class ReservaDTO {

    private Long id;

    private String fecha;

    private String hora;

    private Integer cantidadPersonas;

    private Long clienteId;

    private Long localId;
}