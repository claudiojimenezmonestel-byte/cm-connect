package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;



@Data
@Entity
@Table(name = "estado_solicitud")
public class EstadoSolicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_estado")
    private Integer idEstado;

    @NotBlank(message = "El nombre del estado es obligatorio")
    @Size(max = 50)
    @Column(nullable = false, length = 50, unique = true)
    private String nombre;

    @Size(max = 200)
    private String descripcion;
}