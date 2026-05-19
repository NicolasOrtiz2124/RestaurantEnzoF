package cl.duoc.empleados_service.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class EmpleadoDTO {

    private Long id;

    private String nombre;

    private String cargo;

    private Double salario;

    private String correo;
}