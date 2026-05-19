package cl.duoc.locales_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LocalDTO {
    @NotBlank
    private String nombre;

    @NotBlank
    private String direccion;

    @NotBlank
    private String comuna;

    private String horario;

    private Boolean activo;
}

