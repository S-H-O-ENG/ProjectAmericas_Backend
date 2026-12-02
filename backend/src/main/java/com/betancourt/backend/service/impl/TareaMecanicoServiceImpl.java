package com.betancourt.backend.service.impl;

import com.betancourt.backend.domain.enums.EstadoTareaMecanico;
import com.betancourt.backend.domain.enums.UserRole;
import com.betancourt.backend.dto.TareasMecanico.MecanicoDisponibleDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoRequestDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoResponseDTO;
import com.betancourt.backend.dto.TareasMecanico.TareaMecanicoUpdateDTO;
import com.betancourt.backend.model.Clientes;
import com.betancourt.backend.model.TareaMecanico;
import com.betancourt.backend.model.Usuario;
import com.betancourt.backend.model.Vehiculos;
import com.betancourt.backend.repository.TareaMecanicoRepository;
import com.betancourt.backend.repository.UsuarioRepository;
import com.betancourt.backend.repository.VehiculosRepository;
import com.betancourt.backend.service.TareaMecanicoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TareaMecanicoServiceImpl implements TareaMecanicoService {

    private final TareaMecanicoRepository tareaMecanicoRepository;
    private final VehiculosRepository vehiculosRepository;
    private final UsuarioRepository usuarioRepository;

    public TareaMecanicoServiceImpl(TareaMecanicoRepository tareaMecanicoRepository,
                                    VehiculosRepository vehiculosRepository,
                                    UsuarioRepository usuarioRepository) {
        this.tareaMecanicoRepository = tareaMecanicoRepository;
        this.vehiculosRepository = vehiculosRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<MecanicoDisponibleDTO> listarMecanicosDisponibles() {
        return usuarioRepository.findAll()
                .stream()
                .filter(u -> u.getRol() == UserRole.MECANICO && Boolean.TRUE.equals(u.getActivo()))
                .map(u -> new MecanicoDisponibleDTO(
                        u.getIdusuario(),
                        u.getNombre(),
                        u.getApellido(),
                        u.getCorreo()
                ))
                .toList();
    }

    @Override
    @Transactional
    public TareaMecanicoResponseDTO crearTarea(TareaMecanicoRequestDTO dto) {
        if (dto.getMotivo() == null || dto.getMotivo().trim().isEmpty()) {
            throw new RuntimeException("El motivo de ingreso es obligatorio");
        }

        Vehiculos vehiculo = vehiculosRepository.findById(dto.getVehiculoId())
                .orElseThrow(() -> new RuntimeException("Vehículo no encontrado con id: " + dto.getVehiculoId()));

        Usuario mecanico = usuarioRepository.findById(dto.getMecanicoId())
                .orElseThrow(() -> new RuntimeException("Mecánico no encontrado con id: " + dto.getMecanicoId()));

        if (mecanico.getRol() != UserRole.MECANICO) {
            throw new RuntimeException("El usuario seleccionado no tiene rol de MECANICO");
        }

        TareaMecanico tarea = new TareaMecanico();
        tarea.setVehiculo(vehiculo);
        tarea.setMecanico(mecanico);
        tarea.setMotivo(dto.getMotivo().trim());
        tarea.setEstado(EstadoTareaMecanico.PENDIENTE); // Siempre inicia en PENDIENTE

        TareaMecanico guardada = tareaMecanicoRepository.save(tarea);
        return mapearAResponseDTO(guardada);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TareaMecanicoResponseDTO> listarTareasPorCorreoMecanico(String correoMecanico) {
        Usuario mecanico = usuarioRepository.findByCorreo(correoMecanico)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + correoMecanico));

        return tareaMecanicoRepository.findByMecanico_IdusuarioOrderByIdDesc(mecanico.getIdusuario())
                .stream()
                .map(this::mapearAResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TareaMecanicoResponseDTO> listarTodasLasTareas() {
        return tareaMecanicoRepository.findAllByOrderByIdDesc()
                .stream()
                .map(this::mapearAResponseDTO)
                .toList();
    }

    @Override
    @Transactional
    public TareaMecanicoResponseDTO actualizarTarea(Long tareaId, TareaMecanicoUpdateDTO dto, String correoSolicitante) {
        TareaMecanico tarea = tareaMecanicoRepository.findById(tareaId)
                .orElseThrow(() -> new RuntimeException("Tarea no encontrada con id: " + tareaId));

        Usuario solicitante = usuarioRepository.findByCorreo(correoSolicitante)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + correoSolicitante));

        boolean esMecanicoAsignado = tarea.getMecanico() != null
                && tarea.getMecanico().getIdusuario().equals(solicitante.getIdusuario());
        boolean esAdmin = solicitante.getRol() == UserRole.SUPER_ADMIN;

        if (!esMecanicoAsignado && !esAdmin) {
            throw new RuntimeException("No tienes permiso para modificar esta tarea");
        }

        if (dto.getObservaciones() != null) {
            tarea.setObservaciones(dto.getObservaciones().trim());
        }
        if (dto.getEstado() != null) {
            tarea.setEstado(dto.getEstado());
        }

        TareaMecanico actualizada = tareaMecanicoRepository.save(tarea);
        return mapearAResponseDTO(actualizada);
    }

    private TareaMecanicoResponseDTO mapearAResponseDTO(TareaMecanico tarea) {
        TareaMecanicoResponseDTO res = new TareaMecanicoResponseDTO();
        res.setId(tarea.getId());
        res.setMotivo(tarea.getMotivo());
        res.setObservaciones(tarea.getObservaciones());
        res.setEstado(tarea.getEstado());
        res.setFechaCreacion(tarea.getFechaCreacion());

        Usuario mec = tarea.getMecanico();
        if (mec != null) {
            res.setMecanicoId(mec.getIdusuario());
            res.setMecanicoNombre(mec.getNombre());
            res.setMecanicoCorreo(mec.getCorreo());
        }

        Vehiculos veh = tarea.getVehiculo();
        if (veh != null) {
            res.setVehiculoId(veh.getId());
            res.setTipoVehiculo(veh.getTipoVehiculo());
            res.setPlaca(veh.getPlaca());
            res.setMarca(veh.getMarca());
            res.setModelo(veh.getModelo());
            res.setColor(veh.getColor());

            Clientes cli = veh.getCliente();
            if (cli != null) {
                res.setClienteId(cli.getId());
                res.setClienteCedula(cli.getCedula());
                res.setClienteNombre(cli.getNombre());
                res.setClienteApellido(cli.getApellido());
                res.setClienteTelefono(cli.getTelefono());
                res.setClienteCorreo(cli.getCorreo());
            }
        }

        return res;
    }
}