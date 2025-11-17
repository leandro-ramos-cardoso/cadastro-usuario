package com.leandro.cadastro_usuario.infrastructure.repository;

import com.leandro.cadastro_usuario.infrastructure.model.Usuario;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // BuscarPorEmail tem que ser criado pois no JPA nao tem esse metodo, apenas o BuscarPorID
    // Iremos criar como Optinal para evitar o NullPointerException
    // Sempre que uso o Optional sou obrigado a criar uma exception ou uma alternativa para quando o email passado nao exista

   Optional<Usuario> findByEmail(String email);

   // O @Transacional serve para quando der qualquer erro durante a execucao ele nao faz o delete do email.
   @Transactional
   void deleteByEmail(String email);
}
