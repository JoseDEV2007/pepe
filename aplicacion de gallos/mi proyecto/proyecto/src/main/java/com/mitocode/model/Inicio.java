package com.mitocode.model;

import com.mitocode.dto.ApunteClienteDTO;
import com.mitocode.dto.RecordatoriosDTO;
import java.util.List;

public class Inicio {
    private RecordatoriosDTO recordatorios;
    private List<ApunteClienteDTO> apuntes;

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
