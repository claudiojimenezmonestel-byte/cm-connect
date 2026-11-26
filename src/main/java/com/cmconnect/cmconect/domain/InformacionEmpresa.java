package com.cmconnect.cmconect.domain;

import jakarta.persistence.*;
import lombok.Data;

//Como visitante, quiero conocer mas sobre la empresa, para confiar en la calidad de los servicios que ofrece.
@Data
@Entity
@Table(name = "informacion_empresa")
public class InformacionEmpresa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_informacion")
    private Integer idInformacion;

    @Column(name = "objetivo_alcance", columnDefinition = "TEXT")
    private String objetivoAlcance;

    @Column(name = "ubicacion_fisica", length = 200)
    private String ubicacionFisica;

    @Column(columnDefinition = "TEXT")
    private String experiencia;

    @Column(name = "estandares_calidad", columnDefinition = "TEXT")
    private String estandaresCalidad;

    @Column(name = "cobertura_nacional", columnDefinition = "TEXT")
    private String coberturaNacional;

    @Column(name = "equipo_profesional", columnDefinition = "TEXT")
    private String equipoProfesional;
}
