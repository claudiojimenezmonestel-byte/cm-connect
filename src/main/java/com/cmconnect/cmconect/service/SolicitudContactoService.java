package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.EstadoSolicitud;
import com.cmconnect.cmconect.domain.SolicitudContacto;
import com.cmconnect.cmconect.repository.SolicitudContactoRepository;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.springframework.mail.MailException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SolicitudContactoService {

    private static final Logger LOGGER
            = Logger.getLogger(
                    SolicitudContactoService.class.getName()
            );

    private final SolicitudContactoRepository
            solicitudContactoRepository;

    private final EstadoSolicitudService
            estadoSolicitudService;

    private final CorreoService correoService;

    public SolicitudContactoService(
            SolicitudContactoRepository solicitudContactoRepository,
            EstadoSolicitudService estadoSolicitudService,
            CorreoService correoService) {

        this.solicitudContactoRepository
                = solicitudContactoRepository;

        this.estadoSolicitudService
                = estadoSolicitudService;

        this.correoService
                = correoService;
    }

    @Transactional
    public void registrarSolicitud(
            SolicitudContacto solicitud) {

        solicitud.setIdSolicitud(null);

        solicitud.setEstado(
                estadoSolicitudService.obtenerEstadoInicial()
        );

        SolicitudContacto solicitudGuardada
                = solicitudContactoRepository.save(solicitud);

        try {

            correoService.enviarNotificacionNuevaSolicitud(
                    solicitudGuardada
            );

        } catch (MailException ex) {

            /*
             * Aunque falle el correo, la solicitud
             * permanece guardada en la base de datos.
             */
            LOGGER.log(
                    Level.SEVERE,
                    "La solicitud se guardó, pero no se pudo "
                    + "enviar el correo a gerencia.",
                    ex
            );
        }
    }

    @Transactional(readOnly = true)
    public List<SolicitudContacto> listarTodas() {

        return solicitudContactoRepository
                .findAllByOrderByFechaCreacionDesc();
    }

    @Transactional(readOnly = true)
    public List<SolicitudContacto> listarPorEstado(
            String nombreEstado) {

        return solicitudContactoRepository
                .findByEstado_NombreOrderByFechaCreacionDesc(
                        nombreEstado
                );
    }

    @Transactional(readOnly = true)
    public java.util.Optional<SolicitudContacto> buscarPorId(
            Integer id) {

        return solicitudContactoRepository.findById(id);
    }

    @Transactional
    public void cambiarEstado(
            Integer idSolicitud,
            EstadoSolicitud nuevoEstado) {

        SolicitudContacto solicitud
                = solicitudContactoRepository
                        .findById(idSolicitud)
                        .orElseThrow(
                                () -> new IllegalArgumentException(
                                        "La solicitud con ID "
                                        + idSolicitud
                                        + " no existe"
                                )
                        );

        solicitud.setEstado(nuevoEstado);

        solicitudContactoRepository.save(solicitud);
    }

    @Transactional
    public void eliminar(Integer id) {

        if (!solicitudContactoRepository.existsById(id)) {

            throw new IllegalArgumentException(
                    "La solicitud con ID "
                    + id
                    + " no existe"
            );
        }

        solicitudContactoRepository.deleteById(id);
    }
}