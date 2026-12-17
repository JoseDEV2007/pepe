package com.mitocode.controller;

import com.mitocode.dto.InicioDTO;
import com.mitocode.dto.ApunteClienteDTO;
import com.mitocode.dto.ClienteDTO;
import com.mitocode.dto.RecordatoriosDTO;
import com.mitocode.repo.ApunteClienteRepo;
import com.mitocode.repo.IClienteRepo;
import com.mitocode.service.IRecordatoriosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/inicio")
public class InicioController {

    @Autowired
    private IClienteRepo clienteRepo;

    @Autowired
    private IRecordatoriosService recordatoriosService;

    @Autowired
    private ApunteClienteRepo apunteClienteRepo;

    @GetMapping("/{clienteId}")
    public ResponseEntity<InicioDTO> getInicio(@PathVariable Long clienteId) {
        return clienteRepo.findById(clienteId)
                .map(cliente -> {
                    InicioDTO dto = new InicioDTO();

                    // 🔹 Recordatorios (si no hay, devolver objeto vacío)
                    RecordatoriosDTO recordatorios = recordatoriosService.getRecordatoriosByCliente(clienteId);
                    dto.setRecordatorios(recordatorios != null ? recordatorios : new RecordatoriosDTO());

                    // 🔹 Apuntes → convertir entidad a DTO con cliente incluido
                    List<ApunteClienteDTO> apuntesDTO = apunteClienteRepo.findByCliente_Id(clienteId)
                            .stream()
                            .map(apunte -> {
                                ApunteClienteDTO apunteDTO = new ApunteClienteDTO();
                                apunteDTO.setId(apunte.getId());
                                apunteDTO.setTitulo(apunte.getTitulo());
                                apunteDTO.setDescripcion(apunte.getDescripcion());
                                apunteDTO.setFecha(apunte.getFecha());

                                // Cliente dentro del apunte
                                ClienteDTO clienteDTO = new ClienteDTO();
                                clienteDTO.setId(apunte.getCliente().getId());
                                clienteDTO.setNombre(apunte.getCliente().getNombre());
                                clienteDTO.setCorreo(apunte.getCliente().getCorreo());
                                apunteDTO.setCliente(clienteDTO);

                                return apunteDTO;
                            })
                            .collect(Collectors.toList());

                    dto.setApuntes(apuntesDTO.isEmpty() ? new ArrayList<>() : apuntesDTO);

                    return ResponseEntity.ok(dto);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
