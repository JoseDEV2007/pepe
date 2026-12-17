package com.mitocode.dto;

public class AdminDTO {

    private Long id;
    private String correo;

    // ============================================================
    // GETTERS Y SETTERS
    // ============================================================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
}