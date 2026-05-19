package cl.duoc.productos_service.Mapper;

import cl.duoc.productos_service.Dto.ProductoDto;
import cl.duoc.productos_service.Model.Producto;
import org.springframework.stereotype.Component;

// Mapper -> convierte Entity <-> DTO
@Component
public class ProductoMapper {

    // ENTITY -> DTO
    public ProductoDto toDto(Producto producto) {

        ProductoDto dto = new ProductoDto();

        dto.setId(producto.getId());
        dto.setNombre(producto.getNombre());
        dto.setPrecio(producto.getPrecio());
        dto.setStock(producto.getStock());

        return dto;
    }

    // DTO -> ENTITY
    public Producto toEntity(ProductoDto dto) {

        Producto producto = new Producto();

        producto.setId(dto.getId());
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());

        return producto;
    }
}