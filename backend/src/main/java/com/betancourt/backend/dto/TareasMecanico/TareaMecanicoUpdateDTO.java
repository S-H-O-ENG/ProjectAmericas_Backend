package com.betancourt.backend.dto.TareasMecanico;

import com.betancourt.backend.domain.enums.EstadoTareaMecanico;

public class TareaMecanicoUpdateDTO {

    private String observaciones;
    private EstadoTareaMecanico estado;

    public TareaMecanicoUpdateDTO() {}

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public EstadoTareaMecanico getEstado() { return estado; }
    public void setEstado(EstadoTareaMecanico estado) { this.estado = estado; }
}