/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.SolicitudContacto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class CorreoService {

    private final JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String correoRemitente;

    @Value("${app.mail.admin}")
    private String correoAdministrador;

    @Value("${app.mail.enabled}")
    private boolean envioHabilitado;

    public CorreoService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void enviarNotificacionNuevaSolicitud(
            SolicitudContacto solicitud) {

        if (!envioHabilitado) {
            return;
        }

        SimpleMailMessage correo = new SimpleMailMessage();

        correo.setFrom(correoRemitente);
        correo.setTo(correoAdministrador);
        correo.setReplyTo(solicitud.getCorreo());

        correo.setSubject(
                "Nueva solicitud de contacto - C&M Connect"
        );

        correo.setText(construirContenido(solicitud));

        javaMailSender.send(correo);
    }

    private String construirContenido(
            SolicitudContacto solicitud) {

        String nombreServicio =
                solicitud.getServicio() != null
                ? solicitud.getServicio().getNombre()
                : "Consulta general";

        String telefono =
                solicitud.getTelefono() == null
                || solicitud.getTelefono().isBlank()
                ? "No indicado"
                : solicitud.getTelefono();

        return "Se registró una nueva solicitud de contacto "
                + "en C&M Connect.\n\n"

                + "Número de solicitud: "
                + solicitud.getIdSolicitud() + "\n"

                + "Fecha: "
                + solicitud.getFechaCreacion() + "\n"

                + "Nombre: "
                + solicitud.getNombre() + "\n"

                + "Correo del cliente: "
                + solicitud.getCorreo() + "\n"

                + "Teléfono: "
                + telefono + "\n"

                + "Servicio de interés: "
                + nombreServicio + "\n\n"

                + "Mensaje:\n"
                + solicitud.getMensaje() + "\n\n"

                + "Puede revisar la solicitud desde el "
                + "módulo administrativo del sistema.";
    }
}
