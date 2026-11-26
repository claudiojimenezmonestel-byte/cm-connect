package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.AreaEspecialidad;
import com.cmconnect.cmconect.repository.AreaEspecialidadRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AreaEspecialidadService {

    private final AreaEspecialidadRepository areaEspecialidadRepository;

    public AreaEspecialidadService(AreaEspecialidadRepository areaEspecialidadRepository) {
        this.areaEspecialidadRepository = areaEspecialidadRepository;
    }

    //Listado publico de areas activas
    public List<AreaEspecialidad> listarActivas() {
        return areaEspecialidadRepository.findAll().stream()
                .filter(a -> Boolean.TRUE.equals(a.getActivo()))
                .toList();
    }

    public List<AreaEspecialidad> listar() {
        return areaEspecialidadRepository.findAll();
    }

    public void guardar(AreaEspecialidad areaEspecialidad) {
        areaEspecialidadRepository.save(areaEspecialidad);
    }

    public AreaEspecialidad buscarPorId(Integer id) {
        return areaEspecialidadRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        areaEspecialidadRepository.deleteById(id);
    }
}
