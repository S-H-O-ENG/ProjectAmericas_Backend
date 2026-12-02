package com.betancourt.backend.dto.TareasMecanico;

public class MecanicoDisponibleDTO {

    private Integer idusuario;
    private String nombre;
    private String apellido;
    private String correo;

    public MecanicoDisponibleDTO() {}

    public MecanicoDisponibleDTO(Integer idusuario, String nombre, String apellido, String correo) {
        this.idusuario = idusuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
    }

    public Integer getIdusuario() { return idusuario; }
    public void setIdusuario(Integer idusuario) { this.idusuario = idusuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}