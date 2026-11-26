package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.ClienteAliado;
import com.cmconnect.cmconect.repository.ClienteAliadoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ClienteAliadoService {

    private final ClienteAliadoRepository clienteAliadoRepository;

    public ClienteAliadoService(ClienteAliadoRepository clienteAliadoRepository) {
        this.clienteAliadoRepository = clienteAliadoRepository;
    }

    //Listado publico de clientes y aliados activos
    public List<ClienteAliado> listarActivos() {
        return clienteAliadoRepository.findAll().stream()
                .filter(c -> Boolean.TRUE.equals(c.getActivo()))
                .toList();
    }

    //Listado completo para administracion
    public List<ClienteAliado> listar() {
        return clienteAliadoRepository.findAll();
    }

    public void guardar(ClienteAliado clienteAliado) {
        clienteAliadoRepository.save(clienteAliado);
    }

    public ClienteAliado buscarPorId(Integer id) {
        return clienteAliadoRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        clienteAliadoRepository.deleteById(id);
    }
}
