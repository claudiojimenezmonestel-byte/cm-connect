package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.domain.ClienteAliado;
import com.cmconnect.cmconect.service.ClienteAliadoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

//HU-15: Como visitante, quiero visualizar los clientes y aliados de la empresa, para conocer su respaldo y trayectoria.
//Como administrador, quiero gestionar los clientes y aliados, para mantener actualizado el contenido del sitio web.

@Controller
@RequestMapping("/clientes")
public class ClienteAliadoController {

    private final ClienteAliadoService clienteAliadoService;

    public ClienteAliadoController(ClienteAliadoService clienteAliadoService) {
        this.clienteAliadoService = clienteAliadoService;
    }

    //Vista publica, solo clientes/aliados activos
    @GetMapping
    public String listadoPublico(Model model) {
        model.addAttribute("clientes", clienteAliadoService.listarActivos());
        return "clientes/listado";
    }

    //Listado administrativo (todos, activos e inactivos)
    @GetMapping("/admin")
    public String listadoAdmin(Model model) {
        model.addAttribute("clientes", clienteAliadoService.listar());
        return "clientes/admin";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new ClienteAliado());
        return "clientes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cliente") ClienteAliado cliente, BindingResult result) {
        if (result.hasErrors()) {
            return "clientes/formulario";
        }
        clienteAliadoService.guardar(cliente);
        return "redirect:/clientes/admin";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Integer id, Model model) {
        model.addAttribute("cliente", clienteAliadoService.buscarPorId(id));
        return "clientes/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Integer id) {
        clienteAliadoService.eliminar(id);
        return "redirect:/clientes/admin";
    }
}
