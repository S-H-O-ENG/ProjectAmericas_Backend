package com.betancourt.backend.dto.TareasMecanico;

public class TareaMecanicoRequestDTO {

    private Long vehiculoId;
    private Integer mecanicoId;
    private String motivo;

    public TareaMecanicoRequestDTO() {}

    public Long getVehiculoId() { return vehiculoId; }
    public void setVehiculoId(Long vehiculoId) { this.vehiculoId = vehiculoId; }

    public Integer getMecanicoId() { return mecanicoId; }
    public void setMecanicoId(Integer mecanicoId) { this.mecanicoId = mecanicoId; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }
}