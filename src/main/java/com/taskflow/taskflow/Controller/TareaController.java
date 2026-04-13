package com.taskflow.taskflow.Controller;

import com.taskflow.taskflow.Model.Estado;
import com.taskflow.taskflow.Model.Tarea;
import com.taskflow.taskflow.Service.TareaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * CAPA DE CONTROLADOR (Entry Point):
 * Expone los endpoints REST de la API de tareas.
 * Recibe las solicitudes HTTP y las delega al Service.
 * Nunca accede directamente al Repository.
 */
@RestController
@RequestMapping("/tareas")
public class TareaController {

    @Autowired
    private TareaService service;

    /**
     * MÉTODO GET: Obtener todas las tareas.
     * URL: GET localhost:8080/tareas
     * @return 200 OK con la lista completa
     */
    @GetMapping
    public ResponseEntity<List<Tarea>> getAll() {
        return ResponseEntity.ok(service.listarTodas());
    }

    /**
     * MÉTODO GET: Obtener una tarea por ID.
     * URL: GET localhost:8080/tareas/{id}
     * @return 200 OK con la tarea, o 404 si no existe
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Tarea> tarea = service.buscarPorId(id);
        if (tarea.isPresent()) {
            return ResponseEntity.ok(tarea.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Tarea no encontrada"));
    }

    /**
     * MÉTODO POST: Crear una nueva tarea.
     * URL: POST localhost:8080/tareas
     * @return 201 Created con la tarea creada
     */
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Tarea tarea) {
        try {
            Tarea nueva = service.crear(tarea);
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * MÉTODO PUT: Actualizar una tarea existente.
     * URL: PUT localhost:8080/tareas/{id}
     * @return 200 OK con la tarea actualizada, o 404 si no existe
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Tarea tarea) {
        try {
            Optional<Tarea> actualizada = service.actualizar(id, tarea);
            if (actualizada.isPresent()) {
                return ResponseEntity.ok(actualizada.get());
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", "Tarea no encontrada"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * MÉTODO DELETE: Eliminar una tarea.
     * URL: DELETE localhost:8080/tareas/{id}
     * @return 204 No Content si se eliminó, o 404 si no existe
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);
        if (eliminado) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("error", "Tarea no encontrada"));
    }

    /**
     * MÉTODO GET: Filtrar tareas por estado.
     * URL: GET localhost:8080/tareas/estado/PENDIENTE
     * @return 200 OK con la lista filtrada
     */
    @GetMapping("/estado/{estado}")
    public ResponseEntity<?> getByEstado(@PathVariable Estado estado) {
        List<Tarea> resultado = service.listarPorEstado(estado);
        return ResponseEntity.ok(resultado);
    }
}