package com.caso2.service;

import com.caso2.domain.Evento;
import com.caso2.repository.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EventoService {

    @Autowired
    private EventoRepository eventoRepository;

    @Transactional(readOnly = true)
    public List<Evento> listarStatus(boolean activo) {
        return eventoRepository.findByActivo(activo);
    }
    
    @Transactional(readOnly = true)
    public List<Evento> getEventos() {
        return eventoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Evento getEvento(Long id) {
        return eventoRepository.findById(id).orElse(null);
    }

    @Transactional
    public void save(Evento evento) {
        eventoRepository.save(evento);
    }

    @Transactional
    public void delete(Evento evento) {
        eventoRepository.delete(evento);
    }

    
    @Transactional(readOnly = true)
    public List<Evento> buscarPorNombre(String nombre) {
        return eventoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Transactional(readOnly = true)
    public Long contarActivos() {
        return eventoRepository.countByActivo(true);
    }
}
