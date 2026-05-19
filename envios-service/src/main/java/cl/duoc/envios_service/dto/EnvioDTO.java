package cl.duoc.envios_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EnvioDTO {

    private Long id;

    private Long pedidoId;

    private String direccion;

    private String estado;

    private String fechaEnvio;
}