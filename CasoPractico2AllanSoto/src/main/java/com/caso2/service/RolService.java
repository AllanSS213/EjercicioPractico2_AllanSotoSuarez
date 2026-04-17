package com.caso2.service;

import com.caso2.domain.Rol;
import com.caso2.repository.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    @Transactional(readOnly = true)
    public List<Rol> getRoles() {
        return rolRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Rol getRol(Long id) {
        return rolRepository.findById(id).orElse(null);
    }
    
    @Transactional(readOnly = true)
    public Rol findByNombre(String nombre) {
        return rolRepository.findByNombre(nombre);
    }

    @Transactional
    public void save(Rol rol) {
        rolRepository.save(rol);
    }

    @Transactional
    public void delete(Rol rol) {
        rolRepository.delete(rol);
    }
}
