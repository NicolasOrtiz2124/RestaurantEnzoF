package cl.duoc.inventario_service.service;

import cl.duoc.inventario_service.dto.InventarioDTO;

import cl.duoc.inventario_service.feign.LocalFeign;
import cl.duoc.inventario_service.feign.ProductoFeign;

import cl.duoc.inventario_service.mapper.InventarioMapper;
import cl.duoc.inventario_service.model.Inventario;
import cl.duoc.inventario_service.repository.InventarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository repository;

    // =====================================
    // FEIGN → productos-service
    // =====================================
    @Autowired
    private ProductoFeign productoFeign;

    // =====================================
    // FEIGN → locales-service
    // =====================================
    @Autowired
    private LocalFeign localFeign;

    // =====================================
    // GUARDAR INVENTARIO
    // =====================================
    public InventarioDTO guardar(InventarioDTO dto) {

        // VALIDAR PRODUCTO
        productoFeign.buscarProducto(dto.getProductoId());

        // VALIDAR LOCAL
        localFeign.buscarLocal(dto.getLocalId());

        Inventario inventario = InventarioMapper.toEntity(dto);

        inventario = repository.save(inventario);

        return InventarioMapper.toDTO(inventario);
    }

    // =====================================
    // LISTAR
    // =====================================
    public List<Inventario> listar() {
        return repository.findAll();
    }
}