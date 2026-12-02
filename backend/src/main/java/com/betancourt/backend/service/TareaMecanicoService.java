package com.betancourt.backend.service;

import com.betancourt.backend.dto.TareasMecanico.MecanicoDisponibleDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoRequestDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoResponseDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoUpdateDTO;

import java.util.List;

public interface TareaMecanicoService {
    List<MecanicoDisponibleDTO> listarMecanicosDisponibles();
    TareaMecanicoResponseDTO crearTarea(TareaMecanicoRequestDTO dto);
    List<TareaMecanicoResponseDTO> listarTareasPorCorreoMecanico(String correoMecanico);
    List<TareaMecanicoResponseDTO> listarTodasLasTareas();
    TareaMecanicoResponseDTO actualizarTarea(Long tareaId, TareaMecanicoUpdateDTO dto, String correoSolicitante);
}