package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.AreaEspecialidad;
import com.cmconnect.cmconect.service.AreaEspecialidadService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//Como visitante, quiero visualizar las areas de especialidad de la empresa, para conocer en que sectores trabaja Grupo C&M.

@Controller
@RequestMapping("/areas")
public class AreaEspecialidadController {

    private final AreaEspecialidadService areaEspecialidadService;

    public AreaEspecialidadController(AreaEspecialidadService areaEspecialidadService) {
        this.areaEspecialidadService = areaEspecialidadService;
    }

    //Vista publica, solo areas activas
    @GetMapping
    public String listadoPublico(Model model) {
        model.addAttribute("areas", areaEspecialidadService.listarActivas());
        return "areas/listado";
    }

    // Gestion administrativa de areas
    @GetMapping("/admin")
    public String listadoAdmin(Model model) {
        model.addAttribute("areas", areaEspecialidadService.listar());
        return "areas/admin";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("area", new AreaEspecialidad());
        return "areas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("area") AreaEspecialidad area, BindingResult result) {
        if (result.hasErrors()) {
            return "areas/formulario";
        }
        areaEspecialidadService.guardar(area);
        return "redirect:/areas/admin";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("area", areaEspecialidadService.buscarPorId(id));
        return "areas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        areaEspecialidadService.eliminar(id);
        return "redirect:/areas/admin";
    }
}
