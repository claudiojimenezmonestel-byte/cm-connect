package com.cmconnect.cmconect.repository;

import com.cmconnect.cmconect.domain.EstadoSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EstadoSolicitudRepository extends JpaRepository<EstadoSolicitud, Integer> {

    Optional<EstadoSolicitud> findByNombre(String nombre);
}