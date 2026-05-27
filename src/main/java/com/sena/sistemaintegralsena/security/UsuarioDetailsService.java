package com.sena.sistemaintegralsena.security;

import com.sena.sistemaintegralsena.entity.EstadoUsuario;
import com.sena.sistemaintegralsena.entity.Usuario;

import com.sena.sistemaintegralsena.repository.UsuarioRepository;

import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service 
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository; 
    }

@Override
public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

    Usuario usuario = usuarioRepository.findByEmail(email)
            .orElseThrow(() ->
                    new UsernameNotFoundException("Usuario no encontrado"));

    // ❌ Bloquear si NO fue aprobado
    if (usuario.getEstado() != EstadoUsuario.APROBADO) {
        throw new DisabledException("Tu cuenta está pendiente de aprobación");
    }

    // ❌ Bloquear si está inactivado
    if (!usuario.isEnabled()) {
        throw new DisabledException("Tu cuenta fue desactivada");
    }

    return UsuarioPrincipal.build(usuario);
}

}