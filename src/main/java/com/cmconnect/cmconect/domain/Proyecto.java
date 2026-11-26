package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//Entidad Proyecto: portafolio de proyectos ejecutados por Grupo C&M.
//Como visitante, quiero visualizar los proyectos realizados por la empresa, para conocer su experiencia.
//Como administrador, quiero gestionar el portafolio de proyectos, para mantener actualizado el sitio web.

@Data
@Entity
@Table(name = "proyecto")
public class Proyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proyecto")
    private Integer idProyecto;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String nombre;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Size(max = 200)
    private String ubicacion;
    
    @Column(name = "imagen_url", columnDefinition = "TEXT")
    private String imagenUrl;

    @Column(name = "año_ejecucion")
    private Integer anioEjecucion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_categoria", nullable = true)
    private CategoriaProyecto categoria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cliente")
    private ClienteAliado cliente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_planta")
    private PlantaIngenieria planta;

    private Boolean activo = true;
}
