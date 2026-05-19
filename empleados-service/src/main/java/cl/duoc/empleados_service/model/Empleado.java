package cl.duoc.empleados_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "empleados")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    private String cargo;

    private Double salario;

    private String correo;
}