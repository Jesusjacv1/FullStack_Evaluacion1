package com.taskflow.taskflow.Service;

import com.taskflow.taskflow.Model.Estado;
import com.taskflow.taskflow.Model.Tarea;
import com.taskflow.taskflow.Repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * CAPA DE SERVICIO:
 * Contiene la lógica de negocio para la gestión de tareas.
 * Coordina las operaciones entre el Controller y el Repository.
 * Es el único punto que conoce las reglas del negocio.
 */
@Service
public class TareaService {

    @Autowired
    private TareaRepository repository;

    /**
     * Retorna todas las tareas registradas en el sistema.
     * @return lista completa de tareas
     */
    public List<Tarea> listarTodas() {
        return repository.findAll();
    }

    /**
     * Busca una tarea por su ID.
     * @param id identificador de la tarea
     * @return Optional con la tarea si existe
     */
    public Optional<Tarea> buscarPorId(Long id) {
        return repository.findById(id);
    }

    /**
     * Registra una nueva tarea en el sistema.
     * Valida campos obligatorios y asigna la fecha de creación automáticamente.
     * @param tarea objeto con los datos de la nueva tarea
     * @return la tarea creada con su ID y fechaCreacion asignados
     * @throws IllegalArgumentException si algún campo obligatorio está vacío o nulo
     */
    public Tarea crear(Tarea tarea) {
        // Validar que el titulo no esté vacío
        if (tarea.getTitulo() == null || tarea.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El campo titulo no puede estar vacío");
        }
        // Validar que la descripcion no esté vacía
        if (tarea.getDescripcion() == null || tarea.getDescripcion().isBlank()) {
            throw new IllegalArgumentException("El campo descripcion no puede estar vacío");
        }
        // Validar que el responsable no esté vacío
        if (tarea.getResponsable() == null || tarea.getResponsable().isBlank()) {
            throw new IllegalArgumentException("El campo responsable no puede estar vacío");
        }
        // Validar que fechaLimite no sea nula
        if (tarea.getFechaLimite() == null) {
            throw new IllegalArgumentException("La fecha limite es obligatoria");
        }
        // Asignar fechaCreacion automáticamente (no la envía el cliente)
        tarea.setFechaCreacion(LocalDate.now());
        // Delegar al repository para guardar
        return repository.save(tarea);
    }

    /**
     * Actualiza los datos de una tarea existente.
     * @param id identificador de la tarea a actualizar
     * @param tarea objeto con los nuevos datos
     * @return Optional con la tarea actualizada
     */
    public Optional<Tarea> actualizar(Long id, Tarea tarea) {
        // Validar campos obligatorios antes de actualizar
        if (tarea.getTitulo() == null || tarea.getTitulo().isBlank()) {
            throw new IllegalArgumentException("El campo titulo no puede estar vacío");
        }
        if (tarea.getResponsable() == null || tarea.getResponsable().isBlank()) {
            throw new IllegalArgumentException("El campo responsable no puede estar vacío");
        }
        if (tarea.getFechaLimite() == null) {
            throw new IllegalArgumentException("La fecha limite es obligatoria");
        }
        return repository.update(id, tarea);
    }

    /**
     * Elimina una tarea del sistema por su ID.
     * @param id identificador de la tarea a eliminar
     * @return true si se eliminó, false si no se encontró
     */
    public boolean eliminar(Long id) {
        return repository.delete(id);
    }

    /**
     * REGLA DE NEGOCIO: Filtra las tareas según su estado.
     * @param estado estado a buscar (PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA)
     * @return lista de tareas que coinciden con el estado
     */
    public List<Tarea> listarPorEstado(Estado estado) {
        return repository.findAll().stream()
                .filter(t -> t.getEstado() == estado)
                .collect(Collectors.toList());
    }
}