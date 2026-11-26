package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//Entidad PlantaIngenieria: catalogo de tipos de plantas industriales que disena la empresa
//(corte, pulpeo, congelado de frutas, etc.)
//Como visitante, quiero visualizar las plantas de ingenieria que ofrece la empresa, para conocer sus capacidades tecnicas.

@Data
@Entity
@Table(name = "planta_ingenieria")
public class PlantaIngenieria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_planta")
    private Integer idPlanta;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 120)
    @Column(nullable = false, length = 120)
    private String nombre;

    @Size(max = 80)
    private String tipo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Size(max = 100)
    private String capacidad;

    private Boolean activo = true;
}
