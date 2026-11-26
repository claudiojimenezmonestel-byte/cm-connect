package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.Proyecto;
import com.cmconnect.cmconect.repository.ProyectoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
public class ProyectoService {

    private final ProyectoRepository proyectoRepository;
    private final FirebaseStorageService firebaseStorageService;

    public ProyectoService(ProyectoRepository proyectoRepository,
                            FirebaseStorageService firebaseStorageService) {
        this.proyectoRepository = proyectoRepository;
        this.firebaseStorageService = firebaseStorageService;
    }

    //Listado publico de proyectos activos (portafolio)
    public List<Proyecto> listarActivos() {
        return proyectoRepository.findAll().stream()
                .filter(p -> Boolean.TRUE.equals(p.getActivo()))
                .toList();
    }

    //Listado completo para administracion
    public List<Proyecto> listar() {
        return proyectoRepository.findAll();
    }

    //Guarda el proyecto y, si viene una imagen, la sube a Firebase y actualiza la URL
    public void guardar(Proyecto proyecto, MultipartFile imagenFile) {
        proyectoRepository.save(proyecto);
        if (imagenFile != null && !imagenFile.isEmpty()) {
            try {
                String ruta = firebaseStorageService.uploadImage(imagenFile, "proyecto", proyecto.getIdProyecto());
                proyecto.setImagenUrl(ruta);
                proyectoRepository.save(proyecto);
            } catch (Exception e) {
                System.out.println("ERROR al subir imagen a Firebase: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public Proyecto buscarPorId(Integer id) {
        return proyectoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        proyectoRepository.deleteById(id);
    }
}