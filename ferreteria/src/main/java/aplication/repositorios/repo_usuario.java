package aplication.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import aplication.Entity.usuario;

@Repository
public interface repo_usuario extends JpaRepository<aplication.Entity.usuario, Long> {
    Optional <usuario> findByusuario(String usuario);

}
