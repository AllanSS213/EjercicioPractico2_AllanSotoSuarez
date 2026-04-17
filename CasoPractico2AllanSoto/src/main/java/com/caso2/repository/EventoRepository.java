package com.caso2.repository;

import com.caso2.domain.Evento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Date;
import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Long> {
    
    
    List<Evento> findByActivo(boolean activo);
    
    List<Evento> findByFechaBetween(Date fechaInicio, Date fechaFin);
    
    List<Evento> findByNombreContainingIgnoreCase(String nombre);

    Long countByActivo(boolean activo);
}
