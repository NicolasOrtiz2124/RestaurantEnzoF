package cl.duoc.locales_service.controller;

import cl.duoc.locales_service.dto.LocalDTO;
import cl.duoc.locales_service.model.Local;
import cl.duoc.locales_service.service.LocalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locales")
@RequiredArgsConstructor
public class LocalController {

    private final LocalService service;

    @PostMapping
    public ResponseEntity<Local> crear(@Valid @RequestBody LocalDTO dto) {

        return ResponseEntity.ok(service.crear(dto));
    }

    @GetMapping
    public ResponseEntity<List<Local>> listar() {

        return ResponseEntity.ok(service.listar());
    }
}