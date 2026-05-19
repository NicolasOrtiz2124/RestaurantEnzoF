package cl.duoc.envios_service.repository;

import cl.duoc.envios_service.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnvioRepository extends JpaRepository<Envio, Long> {
}