package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.CategoriaProyecto;
import com.cmconnect.cmconect.repository.CategoriaProyectoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaProyectoService {

    private final CategoriaProyectoRepository categoriaProyectoRepository;

    public CategoriaProyectoService(CategoriaProyectoRepository categoriaProyectoRepository) {
        this.categoriaProyectoRepository = categoriaProyectoRepository;
    }

    //Listado publico de categorias activas
    public List<CategoriaProyecto> listarActivas() {
        return categoriaProyectoRepository.findAll().stream()
                .filter(c -> Boolean.TRUE.equals(c.getActivo()))
                .toList();
    }

    //Listado completo para administracion
    public List<CategoriaProyecto> listar() {
        return categoriaProyectoRepository.findAll();
    }

    public void guardar(CategoriaProyecto categoriaProyecto) {
        categoriaProyectoRepository.save(categoriaProyecto);
    }

    public CategoriaProyecto buscarPorId(Integer id) {
        return categoriaProyectoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        categoriaProyectoRepository.deleteById(id);
    }
}
