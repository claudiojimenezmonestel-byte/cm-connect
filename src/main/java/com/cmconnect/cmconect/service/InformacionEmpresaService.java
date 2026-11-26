package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.InformacionEmpresa;
import com.cmconnect.cmconect.repository.InformacionEmpresaRepository;
import org.springframework.stereotype.Service;

@Service
public class InformacionEmpresaService {

    private final InformacionEmpresaRepository informacionEmpresaRepository;

    public InformacionEmpresaService(InformacionEmpresaRepository informacionEmpresaRepository) {
        this.informacionEmpresaRepository = informacionEmpresaRepository;
    }

    //Aquí la info de la empresa se maneja como un unico registro.
    // Si todavia no existe, se crea uno vacio para que el admin lo complete.
    public InformacionEmpresa obtener() {
        return informacionEmpresaRepository.findAll()
                .stream()
                .findFirst()
                .orElseGet(InformacionEmpresa::new);
    }

    public void guardar(InformacionEmpresa informacionEmpresa) {
        informacionEmpresaRepository.save(informacionEmpresa);
    }
}
