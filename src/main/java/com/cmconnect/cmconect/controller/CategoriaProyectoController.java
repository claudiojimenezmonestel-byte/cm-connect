package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.CategoriaProyecto;
import com.cmconnect.cmconect.service.CategoriaProyectoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//HU-4: Como administrador, quiero gestionar las categorias de proyectos,
//para mantener organizado el portafolio de proyectos del sitio web.

@Controller
@RequestMapping("/categorias")
public class CategoriaProyectoController {

    private final CategoriaProyectoService categoriaProyectoService;

    public CategoriaProyectoController(CategoriaProyectoService categoriaProyectoService) {
        this.categoriaProyectoService = categoriaProyectoService;
    }

    //Listado administrativo (todas, activas e inactivas)
    @GetMapping("/admin")
    public String listadoAdmin(Model model) {
        model.addAttribute("categorias", categoriaProyectoService.listar());
        return "categorias/admin";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("categoria", new CategoriaProyecto());
        return "categorias/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("categoria") CategoriaProyecto categoria, BindingResult result) {
        if (result.hasErrors()) {
            return "categorias/formulario";
        }
        categoriaProyectoService.guardar(categoria);
        return "redirect:/categorias/admin";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("categoria", categoriaProyectoService.buscarPorId(id));
        return "categorias/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        categoriaProyectoService.eliminar(id);
        return "redirect:/categorias/admin";
    }
}
