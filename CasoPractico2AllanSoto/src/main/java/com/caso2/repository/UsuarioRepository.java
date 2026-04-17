package com.caso2.repository;

import com.caso2.domain.Usuario;
import com.caso2.domain.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByEmail(String email);
    
    
    List<Usuario> findByRol(Rol rol);
}
