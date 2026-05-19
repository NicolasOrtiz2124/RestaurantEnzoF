package cl.duoc.productos_service.Service;

import cl.duoc.productos_service.Dto.ProductoDto;
import cl.duoc.productos_service.Mapper.ProductoMapper;
import cl.duoc.productos_service.Model.Producto;
import cl.duoc.productos_service.Repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ProductoMapper productoMapper;

    // LISTAR
    public List<ProductoDto> obtenerTodos() {

        return productoRepository.findAll()
                .stream()
                .map(productoMapper::toDto)
                .collect(Collectors.toList());
    }

    // GUARDAR
    public ProductoDto guardar(ProductoDto dto) {

        Producto producto = productoMapper.toEntity(dto);

        producto = productoRepository.save(producto);

        return productoMapper.toDto(producto);
    }

    // BUSCAR POR ID
    public ProductoDto buscarPorId(Long id) {

        Producto producto = productoRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado")
                );

        return productoMapper.toDto(producto);
    }
}