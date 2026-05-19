package cl.duoc.locales_service.service;
import cl.duoc.locales_service.dto.LocalDTO;
import cl.duoc.locales_service.mapper.LocalMapper;
import cl.duoc.locales_service.model.Local;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import cl.duoc.locales_service.repository.LocalRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LocalService {

    private final LocalRepository repository;
    private final LocalMapper mapper;

    public Local crear(LocalDTO dto) {

        Local local = mapper.toEntity(dto);

        return repository.save(local);
    }

    public List<Local> listar() {

        return repository.findAll();
    }
}