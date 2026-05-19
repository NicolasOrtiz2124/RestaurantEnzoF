package cl.duoc.productos_service.Controller;

import cl.duoc.productos_service.Dto.ProductoDto;
import cl.duoc.productos_service.Service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// API REST
@RestController

@RequestMapping("/api/v1/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    // GET -> listar productos
    @GetMapping
    public List<ProductoDto> obtenerTodos(){

        return productoService.obtenerTodos();
    }

    // POST -> guardar producto
    @PostMapping
    public ProductoDto guardar(
            @RequestBody ProductoDto dto
    ){

        return productoService.guardar(dto);
    }

    // GET POR ID
    @GetMapping("/{id}")
    public ProductoDto buscarPorId(
            @PathVariable Long id
    ){

        return productoService.buscarPorId(id);
    }
}