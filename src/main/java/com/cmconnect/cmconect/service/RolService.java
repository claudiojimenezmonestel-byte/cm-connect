/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cmconnect.cmconect.service;

import com.cmconnect.cmconect.domain.Rol;
import com.cmconnect.cmconect.repository.RolRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RolService {

    private final RolRepository rolRepository;

    public RolService(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    public List<Rol> listar() {
        return rolRepository.findAll();
    }

    public void guardar(Rol rol) {
        rolRepository.save(rol);
    }

    public Rol buscarPorId(Integer id) {
        return rolRepository.findById(id).orElse(null);
    }

    public void eliminar(Integer id) {
        rolRepository.deleteById(id);
    }
}