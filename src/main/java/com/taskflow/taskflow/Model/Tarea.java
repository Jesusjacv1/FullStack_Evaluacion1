package com.taskflow.taskflow.Model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

/**
 * Representa la entidad Tarea en el sistema.
 * Contiene todos los atributos que describe una tarea de equipo.
 * Usa Lombok para reducir código repetitivo (getters, setters, constructores).
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tarea {

    /** Identificador único. Se genera automáticamente. */
    private Long id;

    /** Resumen breve de la tarea. Máximo 100 caracteres. */
    @NotBlank(message = "El campo titulo no puede estar vacío")
    @Size(max = 100, message = "El titulo no puede superar los 100 caracteres")
    private String titulo;

    /** Descripción detallada de la actividad a realizar. */
    @NotBlank(message = "El campo descripcion no puede estar vacío")
    private String descripcion;

    /** Estado actual de la tarea: PENDIENTE, EN_PROGRESO, COMPLETADA, CANCELADA. */
    @NotNull(message = "El estado es obligatorio")
    private Estado estado;

    /** Prioridad de la tarea: BAJA, MEDIA, ALTA, URGENTE. */
    @NotNull(message = "La prioridad es obligatoria")
    private Prioridad prioridad;

    /** Nombre del usuario responsable de ejecutar la tarea. */
    @NotBlank(message = "El campo responsable no puede estar vacío")
    private String responsable;

    /** Fecha en que se creó la tarea. Se asigna automáticamente. */
    private LocalDate fechaCreacion;

    /** Fecha máxima para completar la tarea. La envía el cliente. */
    @NotNull(message = "La fecha limite es obligatoria")
    private LocalDate fechaLimite;
}