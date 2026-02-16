package aplication.servicios;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import aplication.repositorios.repo_usuario;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;

@Service
public class UsuarioService implements UserDetailsService {

    @Autowired
    private repo_usuario repoUsuario;
    
    @Override
public UserDetails loadUserByUsername(String username)
 throws UsernameNotFoundException {
    aplication.Entity.usuario usuario = repoUsuario.findByusuario(username)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado: " + username));

    return new User(
    usuario.getUsuario(),
    usuario.getPassword(),
    List.of(new SimpleGrantedAuthority("ROLE_" + usuario.getRol())))  ;
    
 }



}
