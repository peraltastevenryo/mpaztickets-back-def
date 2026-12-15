package com.mpaztickets.ms_usuarios.repository;

import com.mpaztickets.ms_usuarios.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByCorreo(String correo);
    List<Usuario> findByRolIgnoreCase(String rol);
}