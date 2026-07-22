package com.proyecto.demogestionbodegaslogitrack.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Table;
import jakarta.persistence.EntityListeners;

import com.proyecto.demogestionbodegaslogitrack.listener.AuditoriaListener;

@Entity
@EntityListeners(AuditoriaListener.class)
@Table(name = "bodegas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Bodega {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la bodega es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La ubicación es obligatoria")
    @Size(min = 3, max = 150, message = "La ubicación debe tener entre 3 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String ubicacion;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser mayor o igual a 1")
    @Column(nullable = false)
    private Integer capacidad;

    @NotBlank(message = "El encargado es obligatorio")
    @Size(min = 3, max = 100, message = "El encargado debe tener entre 3 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String encargado;

}
