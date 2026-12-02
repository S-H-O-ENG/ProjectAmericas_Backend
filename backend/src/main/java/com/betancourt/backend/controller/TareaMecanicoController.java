package com.betancourt.backend.controller;

import com.betancourt.backend.dto.TareasMecanico.MecanicoDisponibleDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoRequestDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoResponseDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoUpdateDTO;
import com.betancourt.backend.service.TareaMecanicoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas-mecanico")
@CrossOrigin(origins = "http://localhost:5173")
public class TareaMecanicoController {

    private final TareaMecanicoService tareaMecanicoService;

    public TareaMecanicoController(TareaMecanicoService tareaMecanicoService) {
        this.tareaMecanicoService = tareaMecanicoService;
    }

    @GetMapping("/mecanicos-disponibles")
    public ResponseEntity<List<MecanicoDisponibleDTO>> listarMecanicosDisponibles() {
        return ResponseEntity.ok(tareaMecanicoService.listarMecanicosDisponibles());
    }

    @PostMapping
    public ResponseEntity<TareaMecanicoResponseDTO> crearTarea(@RequestBody TareaMecanicoRequestDTO dto) {
        TareaMecanicoResponseDTO creada = tareaMecanicoService.crearTarea(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @GetMapping("/mis-tareas")
    public ResponseEntity<List<TareaMecanicoResponseDTO>> listarMisTareas(Authentication authentication) {
        String correo = authentication.getName();
        return ResponseEntity.ok(tareaMecanicoService.listarTareasPorCorreoMecanico(correo));
    }

    @GetMapping
    public ResponseEntity<List<TareaMecanicoResponseDTO>> listarTodas() {
        return ResponseEntity.ok(tareaMecanicoService.listarTodasLasTareas());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TareaMecanicoResponseDTO> actualizarTarea(@PathVariable Long id,
                                                                  @RequestBody TareaMecanicoUpdateDTO dto,
                                                                  Authentication authentication) {
        String correo = authentication.getName();
        return ResponseEntity.ok(tareaMecanicoService.actualizarTarea(id, dto, correo));
    }
}