package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.Servicio;
import com.cmconnect.cmconect.service.ServicioService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//Como visitante, quiero visualizar los servicios que ofrece la empresa, para conocer las soluciones disponibles.
//Como administrador, quiero gestionar la informacion de los servicios,
//para mantener actualizado el contenido del sitio web.
@Controller
@RequestMapping("/servicios")
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    //Vista publica, solo servicios activos
    @GetMapping
    public String listadoPublico(Model model) {
        model.addAttribute("servicios", servicioService.listarActivos());
        return "servicios/listado";
    }

    //Listado administrativo (todos, activos e inactivos)
    @GetMapping("/admin")
    public String listadoAdmin(Model model) {
        model.addAttribute("servicios", servicioService.listar());
        return "servicios/admin";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("servicio", new Servicio());
        return "servicios/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("servicio") Servicio servicio, BindingResult result) {
        if (result.hasErrors()) {
            return "servicios/formulario";
        }
        servicioService.guardar(servicio);
        return "redirect:/servicios/admin";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("servicio", servicioService.buscarPorId(id));
        return "servicios/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        servicioService.eliminar(id);
        return "redirect:/servicios/admin";
    }
}
