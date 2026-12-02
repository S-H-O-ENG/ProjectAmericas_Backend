package com.betancourt.backend.dto.TareasMecanico;

import com.betancourt.backend.domain.enums.EstadoTareaMecanico;
import java.time.LocalDateTime;

public class TareaMecanicoResponseDTO {

    private Long id;
    private String motivo;
    private String observaciones;
    private EstadoTareaMecanico estado;
    private LocalDateTime fechaCreacion;

    // Datos del mecánico
    private Integer mecanicoId;
    private String mecanicoNombre;
    private String mecanicoCorreo;

    // Datos del vehículo
    private Long vehiculoId;
    private String tipoVehiculo;
    private String placa;
    private String marca;
    private String modelo;
    private String color;

    // Datos del cliente
    private Long clienteId;
    private String clienteCedula;
    private String clienteNombre;
    private String clienteApellido;
    private String clienteTelefono;
    private String clienteCorreo;

    public TareaMecanicoResponseDTO() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public EstadoTareaMecanico getEstado() { return estado; }
    public void setEstado(EstadoTareaMecanico estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Integer getMecanicoId() { return mecanicoId; }
    public void setMecanicoId(Integer mecanicoId) { this.mecanicoId = mecanicoId; }

    public String getMecanicoNombre() { return mecanicoNombre; }
    public void setMecanicoNombre(String mecanicoNombre) { this.mecanicoNombre = mecanicoNombre; }

    public String getMecanicoCorreo() { return mecanicoCorreo; }
    public void setMecanicoCorreo(String mecanicoCorreo) { this.mecanicoCorreo = mecanicoCorreo; }

    public Long getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }

    public String getTipoVehiculo() { return tipoVehiculo; }
    public void setTipoVehiculo(String tipoVehiculo) { this.tipoVehiculo = tipoVehiculo; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public String getClienteCedula() { return clienteCedula; }
    public void setClienteCedula(String clienteCedula) { this.clienteCedula = clienteCedula; }

    public String getClienteNombre() { return clienteNombre; }
    public void setClienteNombre(String clienteNombre) { this.clienteNombre = clienteNombre; }

    public String getClienteApellido() { return clienteApellido; }
    public void setClienteApellido(String clienteApellido) { this.clienteApellido = clienteApellido; }

    public String getClienteTelefono() { return clienteTelefono; }
    public void setClienteTelefono(String clienteTelefono) { this.clienteTelefono = clienteTelefono; }

    public String getClienteCorreo() { return clienteCorreo; }
    public void setClienteCorreo(String clienteCorreo) { this.clienteCorreo = clienteCorreo; }
}