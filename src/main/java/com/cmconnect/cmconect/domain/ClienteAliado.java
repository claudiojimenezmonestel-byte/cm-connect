package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

//Entidad ClienteAliado: clientes y empresas aliadas de Grupo C&M.
//Como visitante, quiero visualizar los clientes y aliados de la empresa, para conocer su trayectoria y respaldo.

@Data
@Entity
@Table(name = "cliente_aliado")
public class ClienteAliado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente")
    private Integer idCliente;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String nombre;

    @NotBlank(message = "El tipo es obligatorio")
    @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String tipo; // Cliente o Aliado

    @Size(max = 255)
    @Column(name = "logo_url", length = 255)
    private String logoUrl;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private Boolean activo = true;
}
