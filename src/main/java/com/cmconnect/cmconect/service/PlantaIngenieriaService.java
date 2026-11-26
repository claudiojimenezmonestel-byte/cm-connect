package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.PlantaIngenieria;
import com.cmconnect.cmconect.repository.PlantaIngenieriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlantaIngenieriaService {

    private final PlantaIngenieriaRepository plantaIngenieriaRepository;

    public PlantaIngenieriaService(PlantaIngenieriaRepository plantaIngenieriaRepository) {
        this.plantaIngenieriaRepository = plantaIngenieriaRepository;
    }

    //Listado publico de plantas activas
    public List<PlantaIngenieria> listarActivas() {
        return plantaIngenieriaRepository.findAll().stream()
                .filter(p -> Boolean.TRUE.equals(p.getActivo()))
                .toList();
    }

    //Listado completo para administracion
    public List<PlantaIngenieria> listar() {
        return plantaIngenieriaRepository.findAll();
    }

    public void guardar(PlantaIngenieria plantaIngenieria) {
        plantaIngenieriaRepository.save(plantaIngenieria);
    }

    public PlantaIngenieria buscarPorId(Integer id) {
        return plantaIngenieriaRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        plantaIngenieriaRepository.deleteById(id);
    }
}
