package com.api.prueba_1.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Tarea {
    private long id; // Preguntar al profe si debo hacer que el sistema genere el numero automaticamente en el area de servi?
    @NotBlank(message = "El campo de descripcion es obligatoria. no puede estar vacio")
    private String Descripcion;
    @NotBlank(message ="El campo Estado es obligatorio. No puede estar vacio")// Garantiza que el usuario escriba texto real, no solo espacios.
    private String Estado;
    @NotBlank(message = "El campo Prioridad es Obligatorio. No puede estar vacio")
    private String Prioridad;
    @NotBlank(message = "El campo Responsable es Obligatorio. No puede estar vacio")
    private String Responsable;
    @NotNull(message = "EL campo Fecha es Obligatorio. No puede estar vacio") // Garantiza que la lista no sea null y tenga al menos 1 rol.
    private LocalDate Fecha;

}
