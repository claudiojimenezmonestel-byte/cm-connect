package com.cmconnect.cmconect.repository;

import com.cmconnect.cmconect.domain.SolicitudContacto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudContactoRepository extends JpaRepository<SolicitudContacto, Integer> {

    
    List<SolicitudContacto> findByEstado_NombreOrderByFechaCreacionDesc(String nombreEstado);

    
    List<SolicitudContacto> findAllByOrderByFechaCreacionDesc();
}