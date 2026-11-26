package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.Proyecto;
import com.cmconnect.cmconect.service.CategoriaProyectoService;
import com.cmconnect.cmconect.service.ClienteAliadoService;
import com.cmconnect.cmconect.service.PlantaIngenieriaService;
import com.cmconnect.cmconect.service.ProyectoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

//HU-3: Como visitante, quiero visualizar el portafolio de proyectos realizados por la empresa, para conocer su experiencia.
//Como administrador, quiero gestionar los proyectos del portafolio, para mantener actualizado el contenido del sitio web.
@Controller
@RequestMapping("/proyectos")
public class ProyectoController {

    private final ProyectoService proyectoService;
    private final CategoriaProyectoService categoriaProyectoService;
    private final ClienteAliadoService clienteAliadoService;
    private final PlantaIngenieriaService plantaIngenieriaService;

    public ProyectoController(ProyectoService proyectoService,
                               CategoriaProyectoService categoriaProyectoService,
                               ClienteAliadoService clienteAliadoService,
                               PlantaIngenieriaService plantaIngenieriaService) {
        this.proyectoService = proyectoService;
        this.categoriaProyectoService = categoriaProyectoService;
        this.clienteAliadoService = clienteAliadoService;
        this.plantaIngenieriaService = plantaIngenieriaService;
    }

    //Vista publica, solo proyectos activos (portafolio)
    @GetMapping
    public String listadoPublico(Model model) {
        model.addAttribute("proyectos", proyectoService.listarActivos());
        return "proyectos/listado";
    }

    //Listado administrativo (todos, activos e inactivos)
    @GetMapping("/admin")
    public String listadoAdmin(Model model) {
        model.addAttribute("proyectos", proyectoService.listar());
        return "proyectos/admin";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("proyecto", new Proyecto());
        cargarListasFormulario(model);
        return "proyectos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("proyecto") Proyecto proyecto, BindingResult result,
                           @RequestParam("imagenFile") MultipartFile imagenFile, Model model) {
        if (result.hasErrors()) {
            cargarListasFormulario(model);
            return "proyectos/formulario";
        }
        proyectoService.guardar(proyecto, imagenFile);
        return "redirect:/proyectos/admin";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("proyecto", proyectoService.buscarPorId(id));
        cargarListasFormulario(model);
        return "proyectos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        proyectoService.eliminar(id);
        return "redirect:/proyectos/admin";
    }

    //Carga las listas necesarias para los combos (select) del formulario
    private void cargarListasFormulario(Model model) {
        model.addAttribute("categorias", categoriaProyectoService.listarActivas());
    }
}