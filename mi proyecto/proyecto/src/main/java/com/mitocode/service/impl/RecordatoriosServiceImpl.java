package com.mitocode.service.impl;

import com.mitocode.dto.RecordatoriosDTO;
import com.mitocode.model.Cliente;
import com.mitocode.model.Recordatorios;

import com.mitocode.repo.IClienteRepo;
import com.mitocode.repo.RecordatoriosRepo;
import com.mitocode.service.IRecordatoriosService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class RecordatoriosServiceImpl implements IRecordatoriosService {

    @Autowired
    private RecordatoriosRepo recordatoriosRepo;

    @Autowired
    private IClienteRepo clienteRepo;


    // ============================================================
    // OBTENER RECORDATORIOS
    // ============================================================

    @Override
    public RecordatoriosDTO getRecordatoriosByCliente(Long clienteId) {

        Recordatorios entidad =
                recordatoriosRepo.findByCliente_Id(clienteId)
                        .orElse(null);

        RecordatoriosDTO dto = new RecordatoriosDTO();

        if (entidad != null) {

            dto.setIntervaloLimpiezaMeses(
                    entidad.getIntervaloLimpiezaMeses()
            );

            dto.setIntervaloDesparasitacionMeses(
                    entidad.getIntervaloDesparasitacionMeses()
            );

            dto.setFechaInicioLimpieza(
                    entidad.getFechaInicioLimpieza()
            );

            dto.setFechaInicioDesparasitacion(
                    entidad.getFechaInicioDesparasitacion()
            );


            // ============================
            // FECHAS DE LIMPIEZA
            // ============================

            if (entidad.getFechaInicioLimpieza() != null &&
                    entidad.getIntervaloLimpiezaMeses() > 0) {

                dto.setProximasFechasLimpieza(
                        calcularFechas(
                                entidad.getFechaInicioLimpieza(),
                                entidad.getIntervaloLimpiezaMeses(),
                                3
                        )
                );

            } else {

                dto.setProximasFechasLimpieza(
                        new ArrayList<>()
                );
            }


            // ============================
            // FECHAS DE DESPARASITACIÓN
            // ============================

            if (entidad.getFechaInicioDesparasitacion() != null &&
                    entidad.getIntervaloDesparasitacionMeses() > 0) {

                dto.setProximasFechasDesparasitacion(
                        calcularFechas(
                                entidad.getFechaInicioDesparasitacion(),
                                entidad.getIntervaloDesparasitacionMeses(),
                                3
                        )
                );

            } else {

                dto.setProximasFechasDesparasitacion(
                        new ArrayList<>()
                );
            }

        } else {

            dto.setIntervaloLimpiezaMeses(0);

            dto.setIntervaloDesparasitacionMeses(0);

            dto.setFechaInicioLimpieza(null);

            dto.setFechaInicioDesparasitacion(null);

            dto.setProximasFechasLimpieza(
                    new ArrayList<>()
            );

            dto.setProximasFechasDesparasitacion(
                    new ArrayList<>()
            );
        }

        return dto;
    }


    // ============================================================
    // GUARDAR O ACTUALIZAR
    // ============================================================

    @Override
    public RecordatoriosDTO saveOrUpdateRecordatorios(
            Long clienteId,
            RecordatoriosDTO recordatoriosDTO) {

        // ========================================================
        // BUSCAR CLIENTE
        // ========================================================

        Cliente cliente = clienteRepo.findById(clienteId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "No existe el cliente con ID: " + clienteId
                        )
                );


        // ========================================================
        // BUSCAR RECORDATORIO EXISTENTE
        // O CREAR UNO NUEVO
        // ========================================================

        Recordatorios entidad =
                recordatoriosRepo.findByCliente_Id(clienteId)
                        .orElse(new Recordatorios());


        // ========================================================
        // 🔥 IMPORTANTE: ASIGNAR CLIENTE
        // ========================================================

        entidad.setCliente(cliente);


        // ========================================================
        // GUARDAR INTERVALOS
        // ========================================================

        entidad.setIntervaloLimpiezaMeses(
                recordatoriosDTO.getIntervaloLimpiezaMeses()
        );

        entidad.setIntervaloDesparasitacionMeses(
                recordatoriosDTO.getIntervaloDesparasitacionMeses()
        );


        // ========================================================
        // GUARDAR FECHAS INICIALES
        // ========================================================

        entidad.setFechaInicioLimpieza(
                recordatoriosDTO.getFechaInicioLimpieza()
        );

        entidad.setFechaInicioDesparasitacion(
                recordatoriosDTO.getFechaInicioDesparasitacion()
        );


        // ========================================================
        // GUARDAR EN BASE DE DATOS
        // ========================================================

        entidad = recordatoriosRepo.save(entidad);


        // ========================================================
        // CREAR RESPUESTA
        // ========================================================

        RecordatoriosDTO dto = new RecordatoriosDTO();

        dto.setIntervaloLimpiezaMeses(
                entidad.getIntervaloLimpiezaMeses()
        );

        dto.setIntervaloDesparasitacionMeses(
                entidad.getIntervaloDesparasitacionMeses()
        );

        dto.setFechaInicioLimpieza(
                entidad.getFechaInicioLimpieza()
        );

        dto.setFechaInicioDesparasitacion(
                entidad.getFechaInicioDesparasitacion()
        );


        // ========================================================
        // PRÓXIMAS FECHAS LIMPIEZA
        // ========================================================

        if (entidad.getFechaInicioLimpieza() != null &&
                entidad.getIntervaloLimpiezaMeses() > 0) {

            dto.setProximasFechasLimpieza(
                    calcularFechas(
                            entidad.getFechaInicioLimpieza(),
                            entidad.getIntervaloLimpiezaMeses(),
                            3
                    )
            );

        } else {

            dto.setProximasFechasLimpieza(
                    new ArrayList<>()
            );
        }


        // ========================================================
        // PRÓXIMAS FECHAS DESPARASITACIÓN
        // ========================================================

        if (entidad.getFechaInicioDesparasitacion() != null &&
                entidad.getIntervaloDesparasitacionMeses() > 0) {

            dto.setProximasFechasDesparasitacion(
                    calcularFechas(
                            entidad.getFechaInicioDesparasitacion(),
                            entidad.getIntervaloDesparasitacionMeses(),
                            3
                    )
            );

        } else {

            dto.setProximasFechasDesparasitacion(
                    new ArrayList<>()
            );
        }


        return dto;
    }


    // ============================================================
    // CALCULAR FECHAS DE LIMPIEZA
    // ============================================================

    @Override
    public List<LocalDate> calcularFechasLimpieza(
            Long clienteId,
            int cantidad) {

        Recordatorios config =
                recordatoriosRepo.findByCliente_Id(clienteId)
                        .orElse(null);

        if (config == null ||
                config.getFechaInicioLimpieza() == null ||
                config.getIntervaloLimpiezaMeses() <= 0) {

            return new ArrayList<>();
        }

        return calcularFechas(
                config.getFechaInicioLimpieza(),
                config.getIntervaloLimpiezaMeses(),
                cantidad
        );
    }


    // ============================================================
    // CALCULAR FECHAS DE DESPARASITACIÓN
    // ============================================================

    @Override
    public List<LocalDate> calcularFechasDesparasitacion(
            Long clienteId,
            int cantidad) {

        Recordatorios config =
                recordatoriosRepo.findByCliente_Id(clienteId)
                        .orElse(null);

        if (config == null ||
                config.getFechaInicioDesparasitacion() == null ||
                config.getIntervaloDesparasitacionMeses() <= 0) {

            return new ArrayList<>();
        }

        return calcularFechas(
                config.getFechaInicioDesparasitacion(),
                config.getIntervaloDesparasitacionMeses(),
                cantidad
        );
    }


    // ============================================================
    // MÉTODO PRIVADO PARA CALCULAR FECHAS
    // ============================================================

    private List<LocalDate> calcularFechas(
            LocalDate inicio,
            int intervaloMeses,
            int cantidad) {

        List<LocalDate> fechas = new ArrayList<>();

        if (inicio == null ||
                intervaloMeses <= 0 ||
                cantidad <= 0) {

            return fechas;
        }

        LocalDate fecha = inicio;

        for (int i = 0; i < cantidad; i++) {

            fecha = fecha.plusMonths(intervaloMeses);

            fechas.add(fecha);
        }

        return fechas;
    }
}