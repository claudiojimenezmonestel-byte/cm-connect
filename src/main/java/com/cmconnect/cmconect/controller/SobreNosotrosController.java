package com.cmconnect.cmconect.controller;

import com.cmconnect.cmconect.service.ClienteAliadoService;
import com.cmconnect.cmconect.service.InformacionEmpresaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

//Como visitante, quiero conocer a los clientes y socios comerciales de la empresa,
//para confiar en su respaldo y trayectoria.

@Controller
public class SobreNosotrosController {

    private final ClienteAliadoService clienteAliadoService;
    private final InformacionEmpresaService informacionEmpresaService;

    public SobreNosotrosController(ClienteAliadoService clienteAliadoService,
                                    InformacionEmpresaService informacionEmpresaService) {
        this.clienteAliadoService = clienteAliadoService;
        this.informacionEmpresaService = informacionEmpresaService;
    }

    @GetMapping("/nosotros")
    public String verNosotros(Model model) {
        var activos = clienteAliadoService.listarActivos();
        model.addAttribute("informacion", informacionEmpresaService.obtener());
        model.addAttribute("clientes", activos.stream().filter(c -> "Cliente".equals(c.getTipo())).toList());
        model.addAttribute("aliados", activos.stream().filter(c -> "Aliado".equals(c.getTipo())).toList());
        return "nosotros/informacion";
    }
}
