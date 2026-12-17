package com.mitocode.controller;

import com.mitocode.dto.EntrenamientoDTO;
import com.mitocode.dto.TiempoDto;
import com.mitocode.model.Entrenamiento;
import com.mitocode.model.Tiempo;
import com.mitocode.service.IEntrenamientoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/entrenamientos")
@CrossOrigin(origins = "http://localhost:5197")
public class EntrenamientoController {

    private final IEntrenamientoService service;

    public EntrenamientoController(IEntrenamientoService service) {
        this.service = service;
    }

    // ============================================================
    // CONVERTIR ENTRENAMIENTO -> DTO
    // ============================================================

    private EntrenamientoDTO convertirDTO(Entrenamiento e) {

        EntrenamientoDTO dto = new EntrenamientoDTO();

        dto.setId(e.getId());

        // CLIENTE
        if (e.getCliente() != null) {
            dto.setClienteId(e.getCliente().getId());
        }

        // DATOS
        dto.setPlaca(e.getPlaca());
        dto.setColor(e.getColor());
        dto.setObservaciones(e.getObservaciones());
        dto.setResultado(e.getResultado());
        dto.setFecha(e.getFecha());
        dto.setSexo(e.getSexo());
        dto.setEdadMeses(e.getEdadMeses());

        // ========================================================
        // CAMADA
        // ========================================================
        //
        // Por ahora NO enviamos toda la entidad Camadas.
        // Esto evita que Jackson recorra:
        //
        // Camada -> pollos -> camada -> pollos...
        //
        // y también:
        //
        // Camada -> madrilla
        // Camada -> padrillo
        // etc.
        //
        // ========================================================

        dto.setCamada(null);

        // ========================================================
        // TIEMPOS
        // ========================================================

        List<TiempoDto> tiemposDTO = new ArrayList<>();

        if (e.getTiempos() != null) {

            for (Tiempo tiempo : e.getTiempos()) {

                if (tiempo == null) {
                    continue;
                }

                TiempoDto tiempoDto = new TiempoDto();

                tiempoDto.setValor(tiempo.getValor());
                tiempoDto.setEtiqueta(tiempo.getEtiqueta());

                tiemposDTO.add(tiempoDto);
            }
        }

        dto.setTiempos(tiemposDTO);

        return dto;
    }


    // ============================================================
    // LISTAR TODOS
    // ============================================================

    @GetMapping
    public ResponseEntity<?> listar() {

        try {

            List<Entrenamiento> entrenamientos =
                    service.listar();

            List<EntrenamientoDTO> respuesta =
                    new ArrayList<>();

            for (Entrenamiento e : entrenamientos) {

                respuesta.add(convertirDTO(e));
            }

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al listar entrenamientos: "
                            + e.getMessage());
        }
    }


    // ============================================================
    // LISTAR POR CLIENTE
    // ============================================================

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<?> listarPorCliente(
            @PathVariable Long clienteId) {

        try {

            System.out.println(
                    ">>> GET entrenamientos clienteId="
                            + clienteId
            );

            List<Entrenamiento> entrenamientos =
                    service.listarPorCliente(clienteId);

            List<EntrenamientoDTO> respuesta =
                    new ArrayList<>();

            for (Entrenamiento e : entrenamientos) {

                respuesta.add(convertirDTO(e));
            }

            System.out.println(
                    ">>> Entrenamientos encontrados="
                            + respuesta.size()
            );

            return ResponseEntity.ok(respuesta);

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(
                            "Error al listar entrenamientos por cliente: "
                                    + e.getMessage()
                    );
        }
    }


    // ============================================================
    // OBTENER POR ID
    // ============================================================

    @GetMapping("/{id}")
    public ResponseEntity<?> obtener(
            @PathVariable Long id) {

        try {

            Entrenamiento entrenamiento =
                    service.obtener(id);

            return ResponseEntity.ok(
                    convertirDTO(entrenamiento)
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(
                            "Entrenamiento no encontrado: "
                                    + e.getMessage()
                    );
        }
    }


    // ============================================================
    // CREAR
    // ============================================================

    @PostMapping
    public ResponseEntity<?> crear(
            @RequestBody EntrenamientoDTO dto) {

        try {

            System.out.println(
                    ">>> CREANDO ENTRENAMIENTO"
            );

            System.out.println(
                    "clienteId = "
                            + dto.getClienteId()
            );

            System.out.println(
                    "placa = "
                            + dto.getPlaca()
            );

            Entrenamiento nuevo =
                    service.crear(dto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(convertirDTO(nuevo));

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(
                            "Error al guardar entrenamiento: "
                                    + e.getMessage()
                    );
        }
    }


    // ============================================================
    // CREAR POR CLIENTE
    // ============================================================

    @PostMapping("/cliente/{clienteId}")
    public ResponseEntity<?> crearPorCliente(
            @PathVariable Long clienteId,
            @RequestBody EntrenamientoDTO dto) {

        try {

            dto.setClienteId(clienteId);

            System.out.println(
                    ">>> CREANDO ENTRENAMIENTO"
            );

            System.out.println(
                    "clienteId = " + clienteId
            );

            System.out.println(
                    "placa = " + dto.getPlaca()
            );

            Entrenamiento nuevo =
                    service.crear(dto);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(convertirDTO(nuevo));

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(
                            "Error al guardar entrenamiento: "
                                    + e.getMessage()
                    );
        }
    }


    // ============================================================
    // ACTUALIZAR
    // ============================================================

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody EntrenamientoDTO dto) {

        try {

            Entrenamiento actualizado =
                    service.actualizar(id, dto);

            return ResponseEntity.ok(
                    convertirDTO(actualizado)
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(
                            "Error al actualizar entrenamiento: "
                                    + e.getMessage()
                    );
        }
    }


    // ============================================================
    // ELIMINAR
    // ============================================================

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id) {

        try {

            service.eliminar(id);

            return ResponseEntity.noContent().build();

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(
                            "Error al eliminar entrenamiento: "
                                    + e.getMessage()
                    );
        }
    }


    // ============================================================
    // BUSCAR POR PLACA
    // ============================================================

    @GetMapping("/placa/{placa}")
    public ResponseEntity<?> buscarPorPlaca(
            @PathVariable String placa) {

        try {

            Entrenamiento entrenamiento =
                    service.buscarPorPlaca(placa);

            if (entrenamiento == null) {
                return ResponseEntity.notFound().build();
            }

            return ResponseEntity.ok(
                    convertirDTO(entrenamiento)
            );

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(
                            "Error al buscar entrenamiento por placa: "
                                    + e.getMessage()
                    );
        }
    }
}