package cl.duoc.inventario_service.mapper;

import cl.duoc.inventario_service.dto.InventarioDTO;
import cl.duoc.inventario_service.model.Inventario;

public class InventarioMapper {

    public static InventarioDTO toDTO(Inventario inventario) {

        InventarioDTO dto = new InventarioDTO();

        dto.setId(inventario.getId());
        dto.setProductoId(inventario.getProductoId());
        dto.setLocalId(inventario.getLocalId());
        dto.setStock(inventario.getStock());

        return dto;
    }

    public static Inventario toEntity(InventarioDTO dto) {

        Inventario inventario = new Inventario();

        inventario.setId(dto.getId());
        inventario.setProductoId(dto.getProductoId());
        inventario.setLocalId(dto.getLocalId());
        inventario.setStock(dto.getStock());

        return inventario;
    }
}