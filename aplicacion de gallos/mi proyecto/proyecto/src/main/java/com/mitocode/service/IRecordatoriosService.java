package com.mitocode.service;

import com.mitocode.dto.RecordatoriosDTO;
import java.util.List;

public interface IRecordatoriosService {

    // Obtener configuración de recordatorios de un cliente
    RecordatoriosDTO getRecordatoriosByCliente(Long clienteId);

    // Guardar o actualizar configuración de recordatorios
    RecordatoriosDTO saveOrUpdateRecordatorios(Long clienteId, RecordatoriosDTO recordatorios);

    // Calcular próximas fechas de limpieza
    List<java.time.LocalDate> calcularFechasLimpieza(Long clienteId, int cantidad);

    // Calcular próximas fechas de desparasitación
    List<java.time.LocalDate> calcularFechasDesparasitacion(Long clienteId, int cantidad);
}
