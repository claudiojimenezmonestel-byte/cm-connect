package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.InformacionEmpresa;
import com.cmconnect.cmconect.service.InformacionEmpresaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//Como visitante, quiero conocer mas sobre la empresa, para confiar en la calidad de los servicios que ofrece.
// El administrador mantiene esta informacion actualizada desde /empresa/editar.

@Controller
@RequestMapping("/empresa")
public class InformacionEmpresaController {

    private final InformacionEmpresaService informacionEmpresaService;

    public InformacionEmpresaController(InformacionEmpresaService informacionEmpresaService) {
        this.informacionEmpresaService = informacionEmpresaService;
    }

    //Vista publica con la informacion de la empresa
    @GetMapping
    public String verInformacion(Model model) {
        model.addAttribute("informacion", informacionEmpresaService.obtener());
        return "empresa/informacion";
    }

    // Gestion administrativa
    @GetMapping("/editar")
    public String editar(Model model) {
        model.addAttribute("informacion", informacionEmpresaService.obtener());
        return "empresa/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("informacion") InformacionEmpresa informacionEmpresa, BindingResult result) {
        if (result.hasErrors()) {
            return "empresa/formulario";
        }
        informacionEmpresaService.guardar(informacionEmpresa);
        return "redirect:/empresa";
    }
}
