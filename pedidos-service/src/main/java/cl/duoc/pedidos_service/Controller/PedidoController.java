package cl.duoc.pedidos_service.Controller;

import cl.duoc.pedidos_service.Dto.PedidoDto;
import cl.duoc.pedidos_service.Model.Pedido;
import cl.duoc.pedidos_service.Service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<Pedido> listarTodos(){
        return pedidoService.obtenerTodos();   //aca en "obtenerTodos" me tiraba un error de que PedidoDto estaba mal
                                               // pero al poner Pedido a secass el error en obtener se iba , ni idea el pk
    }
    @PostMapping
    public ResponseEntity<PedidoDto> crear(@Valid @RequestBody PedidoDto dto){
        PedidoDto nuevoPedido = pedidoService.guardar(dto);
        return ResponseEntity.ok(nuevoPedido);
    }
    @GetMapping("/{id}")
    public ResponseEntity<PedidoDto> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }
}

//DOCUMENTACION SOBRE LAS LINEAS 20 Y 21 (SOBRE LOS COMENTARIOS) consejo de chat gpt
// Ese error que comentas en el código de que "al poner Pedido a secas se iba el error"
// ocurre porque tu métodoo obtenerTodos() devolvía
//  una List<Pedido> (Entidad) en lugar de List<PedidoDto>