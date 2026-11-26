package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.EstadoSolicitud;
import com.cmconnect.cmconect.repository.EstadoSolicitudRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class EstadoSolicitudService {

    private final EstadoSolicitudRepository estadoSolicitudRepository;

    public EstadoSolicitudService(EstadoSolicitudRepository estadoSolicitudRepository) {
        this.estadoSolicitudRepository = estadoSolicitudRepository;
    }

    @Transactional(readOnly = true)
    public List<EstadoSolicitud> listar() {
        return estadoSolicitudRepository.findAll();
    }

    @Transactional(readOnly = true)
    public EstadoSolicitud buscarPorId(Integer id) {
        return estadoSolicitudRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public EstadoSolicitud obtenerEstadoInicial() {
        return estadoSolicitudRepository.findByNombre("Nueva")
                .orElseThrow(() -> new IllegalStateException(
                        "No existe el estado 'Nueva'. Verifique los datos iniciales de estado_solicitud."));
    }
}