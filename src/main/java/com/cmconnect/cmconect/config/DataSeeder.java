package com.cmconnect.cmconect.config;

import com.cmconnect.cmconect.domain.EstadoSolicitud;
import com.cmconnect.cmconect.repository.EstadoSolicitudRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

//Carga el catalogo minimo de estado_solicitud al arrancar la aplicacion,
//solo si la tabla esta vacia (evita duplicados si ya se corrieron los scripts SQL manuales).
@Component
public class DataSeeder implements CommandLineRunner {

    private final EstadoSolicitudRepository estadoSolicitudRepository;

    public DataSeeder(EstadoSolicitudRepository estadoSolicitudRepository) {
        this.estadoSolicitudRepository = estadoSolicitudRepository;
    }

    @Override
    public void run(String... args) {
        if (estadoSolicitudRepository.count() == 0) {
            estadoSolicitudRepository.save(crear("Nueva", "Solicitud recien recibida, sin revisar."));
            estadoSolicitudRepository.save(crear("En proceso", "Solicitud en atencion por parte del equipo."));
            estadoSolicitudRepository.save(crear("Atendida", "Solicitud respondida y cerrada."));
            estadoSolicitudRepository.save(crear("Descartada", "Solicitud marcada como spam o no valida."));
        }
    }

    private EstadoSolicitud crear(String nombre, String descripcion) {
        EstadoSolicitud estado = new EstadoSolicitud();
        estado.setNombre(nombre);
        estado.setDescripcion(descripcion);
        return estado;
    }
}