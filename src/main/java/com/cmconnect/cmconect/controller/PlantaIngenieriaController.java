package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.PlantaIngenieria;
import com.cmconnect.cmconect.service.PlantaIngenieriaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//HU-9: Como visitante, quiero visualizar las plantas de ingenieria que disena la empresa, para conocer sus capacidades tecnicas.
//Como administrador, quiero gestionar el catalogo de plantas de ingenieria, para mantener actualizado el contenido del sitio web.

@Controller
@RequestMapping("/plantas")
public class PlantaIngenieriaController {

    private final PlantaIngenieriaService plantaIngenieriaService;

    public PlantaIngenieriaController(PlantaIngenieriaService plantaIngenieriaService) {
        this.plantaIngenieriaService = plantaIngenieriaService;
    }

    //Vista publica, solo plantas activas
    @GetMapping
    public String listadoPublico(Model model) {
        model.addAttribute("plantas", plantaIngenieriaService.listarActivas());
        return "plantas/listado";
    }

    //Listado administrativo (todas, activas e inactivas)
    @GetMapping("/admin")
    public String listadoAdmin(Model model) {
        model.addAttribute("plantas", plantaIngenieriaService.listar());
        return "plantas/admin";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("planta", new PlantaIngenieria());
        return "plantas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("planta") PlantaIngenieria planta, BindingResult result) {
        if (result.hasErrors()) {
            return "plantas/formulario";
        }
        plantaIngenieriaService.guardar(planta);
        return "redirect:/plantas/admin";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("planta", plantaIngenieriaService.buscarPorId(id));
        return "plantas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        plantaIngenieriaService.eliminar(id);
        return "redirect:/plantas/admin";
    }
}
