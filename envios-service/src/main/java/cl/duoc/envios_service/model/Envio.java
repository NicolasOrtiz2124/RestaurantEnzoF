package cl.duoc.envios_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "envios")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long pedidoId;

    private String direccion;

    private String estado;

    private String fechaEnvio;
}