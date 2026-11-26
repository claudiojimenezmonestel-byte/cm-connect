package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.Servicio;
import com.cmconnect.cmconect.repository.ServicioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioService(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    //Listado publico de servicios activos
    public List<Servicio> listarActivos() {
        return servicioRepository.findAll().stream()
                .filter(s -> Boolean.TRUE.equals(s.getActivo()))
                .toList();
    }

    //Listado completo para administracion
    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    public void guardar(Servicio servicio) {
        servicioRepository.save(servicio);
    }

    public Servicio buscarPorId(Integer id) {
        return servicioRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        servicioRepository.deleteById(id);
    }
}
