package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//Entidad CategoriaProyecto: agrupa los proyectos por tipo (Industrial, Civil, Consultoria, etc.)
//Como administrador, quiero gestionar las categorias de proyectos para mantener organizado el portafolio.

@Data
@Entity
@Table(name = "categoria_proyecto")
public class CategoriaProyecto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_categoria")
    private Integer idCategoria;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80)
    @Column(nullable = false, unique = true, length = 80)
    private String nombre;

    @Size(max = 200)
    private String descripcion;

    private Boolean activo = true;
}
