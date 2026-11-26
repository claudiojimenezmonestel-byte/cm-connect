package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.SolicitudContacto;
import com.cmconnect.cmconect.service.EstadoSolicitudService;
import com.cmconnect.cmconect.service.ServicioService;
import com.cmconnect.cmconect.service.SolicitudContactoService;
import jakarta.validation.Valid;
import java.util.Locale;
import java.util.Optional;
import org.springframework.beans.propertyeditors.CustomNumberEditor;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SolicitudContactoController {

    private final SolicitudContactoService solicitudContactoService;
    private final EstadoSolicitudService estadoSolicitudService;
    private final ServicioService servicioService;
    private final MessageSource messageSource;

    public SolicitudContactoController(SolicitudContactoService solicitudContactoService,
                                        EstadoSolicitudService estadoSolicitudService,
                                        ServicioService servicioService,
                                        MessageSource messageSource) {
        this.solicitudContactoService = solicitudContactoService;
        this.estadoSolicitudService = estadoSolicitudService;
        this.servicioService = servicioService;
        this.messageSource = messageSource;
    }
     
    @InitBinder
public void initBinder(WebDataBinder binder) {
    // Permite que el select de "servicio" quede vacio (consulta general)
    // sin que Spring falle al intentar convertir "" a Integer.
    binder.registerCustomEditor(Integer.class, new CustomNumberEditor(Integer.class, true));
}
    

    @GetMapping("/contacto")
    public String formulario(Model model) {
        model.addAttribute("solicitud", new SolicitudContacto());
        model.addAttribute("servicios", servicioService.listarActivos());
        return "contacto/formulario";
    }

    @PostMapping("/contacto/enviar")
    public String enviar(@Valid @ModelAttribute("solicitud") SolicitudContacto solicitud,
                          BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("servicios", servicioService.listarActivos());
            return "contacto/formulario";
        }
        solicitudContactoService.registrarSolicitud(solicitud);
        return "redirect:/contacto/gracias";
    }

    @GetMapping("/contacto/gracias")
    public String gracias() {
        return "contacto/gracias";
    }

    

    @GetMapping("/solicitudes/admin")
    public String listadoAdmin(@RequestParam(required = false) String estado, Model model) {
        var solicitudes = (estado == null || estado.isBlank())
                ? solicitudContactoService.listarTodas()
                : solicitudContactoService.listarPorEstado(estado);
        model.addAttribute("solicitudes", solicitudes);
        model.addAttribute("estados", estadoSolicitudService.listar());
        model.addAttribute("filtroEstado", estado);
        return "solicitudes/admin";
    }

    @GetMapping("/solicitudes/detalle/{idSolicitud}")
    public String detalle(@PathVariable("idSolicitud") Integer idSolicitud, Model model,
                           RedirectAttributes redirectAttributes) {
        Optional<SolicitudContacto> solicitudOpt = solicitudContactoService.buscarPorId(idSolicitud);
        if (solicitudOpt.isEmpty()) {
            redirectAttributes.addFlashAttribute("error",
                    messageSource.getMessage("solicitud.error01", null, Locale.getDefault()));
            return "redirect:/solicitudes/admin";
        }
        model.addAttribute("solicitud", solicitudOpt.get());
        model.addAttribute("estados", estadoSolicitudService.listar());
        return "solicitudes/detalle";
    }

   
    @PostMapping("/solicitudes/cambiarEstado")
    public String cambiarEstado(@RequestParam Integer idSolicitud,
                                 @RequestParam Integer idEstado,
                                 RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle;
        try {
            solicitudContactoService.cambiarEstado(idSolicitud, estadoSolicitudService.buscarPorId(idEstado));
            detalle = "mensaje.actualizado";
        } catch (IllegalArgumentException e) {
            titulo = "error";
            detalle = "solicitud.error01";
        } catch (Exception e) {
            titulo = "error";
            detalle = "solicitud.error03";
        }
        redirectAttributes.addFlashAttribute(titulo, messageSource.getMessage(detalle, null, Locale.getDefault()));
        return "redirect:/solicitudes/detalle/" + idSolicitud;
    }

    @PostMapping("/solicitudes/eliminar/{idSolicitud}")
    public String eliminar(@PathVariable("idSolicitud") Integer idSolicitud, RedirectAttributes redirectAttributes) {
        String titulo = "todoOk";
        String detalle;
        try {
            solicitudContactoService.eliminar(idSolicitud);
            detalle = "mensaje.eliminado";
        } catch (IllegalArgumentException e) {
            titulo = "error";
            detalle = "solicitud.error01";
        } catch (Exception e) {
            titulo = "error";
            detalle = "solicitud.error03";
        }
        redirectAttributes.addFlashAttribute(titulo, messageSource.getMessage(detalle, null, Locale.getDefault()));
        return "redirect:/solicitudes/admin";
    }
}