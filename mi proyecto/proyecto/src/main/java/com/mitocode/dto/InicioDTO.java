package com.mitocode.dto;

import java.util.ArrayList;
import java.util.List;

public class InicioDTO {

    private RecordatoriosDTO recordatorios;
    private List<ApunteClienteDTO> apuntes = new ArrayList<>(); // 🔹 Inicializada para evitar null

    // Getters y Setters
    public RecordatoriosDTO getRecordatorios() {
        return recordatorios;
    }

    public void setRecordatorios(RecordatoriosDTO recordatorios) {
        this.recordatorios = recordatorios;
    }

    public List<ApunteClienteDTO> getApuntes() {
        return apuntes;
    }

    public void setApuntes(List<ApunteClienteDTO> apuntes) {
        this.apuntes = apuntes;
    }
}
