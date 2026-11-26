package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//Entidad Servicio: Como visitante, quiero visualizar los servicios que ofrece la empresa.
//Como administrador voy a gestionar la informacion de los servicios.

@Data
@Entity
@Table(name = "servicio")
public class Servicio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_servicio")
    private Integer idServicio;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "La categoria es obligatoria")
    @Size(max = 80)
    @Column(nullable = false, length = 80)
    private String categoria;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private Boolean activo = true;
}
