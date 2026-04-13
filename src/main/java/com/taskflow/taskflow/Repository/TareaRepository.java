package com.taskflow.taskflow.Repository;

import com.taskflow.taskflow.Model.Tarea;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * CAPA DE REPOSITORIO:
 * Simula la persistencia de datos en memoria (sin base de datos).
 * Contiene la lista de tareas y todas las operaciones CRUD.
 */
@Repository
public class TareaRepository {

    /** Lista que simula la tabla de tareas en la base de datos. */
    private List<Tarea> tareas = new ArrayList<>();

    /** Contador para generar IDs únicos automáticamente. */
    private Long contadorId = 1L;

    /** Constructor con datos iniciales (Seed) para pruebas. */
    public TareaRepository() {
        tareas.add(new Tarea(contadorId++, "Preparar informe Q1", "Elaborar slides con resultados del primer trimestre.",
                com.taskflow.taskflow.Model.Estado.PENDIENTE,
                com.taskflow.taskflow.Model.Prioridad.ALTA,
                "ana.garcia", java.time.LocalDate.now(), java.time.LocalDate.of(2025, 5, 15)));
        tareas.add(new Tarea(contadorId++, "Revisar bugs producción", "Analizar errores reportados en el ambiente productivo.",
                com.taskflow.taskflow.Model.Estado.EN_PROGRESO,
                com.taskflow.taskflow.Model.Prioridad.URGENTE,
                "carlos.lopez", java.time.LocalDate.now(), java.time.LocalDate.of(2025, 4, 20)));
    }

    /** SELECT * FROM tareas — Retorna la lista completa de tareas. */
    public List<Tarea> findAll() {
        return tareas;
    }

    /** SELECT * FROM tareas WHERE id = ? — Busca una tarea por su ID. */
    public Optional<Tarea> findById(Long id) {
        return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    /** INSERT INTO tareas — Guarda una nueva tarea asignándole un ID. */
    public Tarea save(Tarea tarea) {
        tarea.setId(contadorId++);
        tareas.add(tarea);
        return tarea;
    }

    /** UPDATE tareas SET ... WHERE id = ? — Actualiza una tarea existente. */
    public Optional<Tarea> update(Long id, Tarea tareaActualizada) {
        Optional<Tarea> existente = findById(id);
        if (existente.isPresent()) {
            Tarea t = existente.get();
            t.setTitulo(tareaActualizada.getTitulo());
            t.setDescripcion(tareaActualizada.getDescripcion());
            t.setEstado(tareaActualizada.getEstado());
            t.setPrioridad(tareaActualizada.getPrioridad());
            t.setResponsable(tareaActualizada.getResponsable());
            t.setFechaLimite(tareaActualizada.getFechaLimite());
            return Optional.of(t);
        }
        return Optional.empty();
    }

    /** DELETE FROM tareas WHERE id = ? — Elimina una tarea. */
    public boolean delete(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }
}