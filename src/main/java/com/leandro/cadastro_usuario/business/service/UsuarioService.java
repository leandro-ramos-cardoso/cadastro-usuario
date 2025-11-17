package com.leandro.cadastro_usuario.business.service;

import com.leandro.cadastro_usuario.infrastructure.model.Usuario;
import com.leandro.cadastro_usuario.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public void salvarUsuario(Usuario usuario) {
        // salva e fecha a conexao com o banco de dados
        usuarioRepository.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {

        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));
    }

    public void deletaUsuarioPorEmail(String email) {

        usuarioRepository.deleteByEmail(email);
    }

    // No update se eu usar o .save para sempre que eu for atualizar por exemplo so o email
    // eu terei que sempre passar todos os outros campos da tabela usuario
    // se eu nao passar junto do email os outros campos para o .save, eu perco tudo gravado e gravar so o email
    // PUT com .save sem todos os dados (Corre risco de perder todas as linhas do banco)

    // Quero so atualizar o email (ternario) ou (mapstructure)

    public void atualizarUsuarioPorId(Integer id, Usuario usuario) {
        // PASSO 01 - Buscar dados do usuario
        Usuario usuarioModel = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));

        // PASSO 02 - Ver qual os dados que o usuario me passou (No postman, frontend)
        // O que ele passou irei atualizar
        // Os que não foram passados (que forem null) pegar de volta da minha entity e jogar no banco de dados

        // Como saber se o usuario passou o email atraves do body
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ?
                        usuario.getEmail() : usuarioModel.getEmail())
                .nome(usuario.getNome() != null ?
                        usuario.getNome() : usuarioModel.getNome())
                .id(usuarioModel.getId())
                .build();
        usuarioRepository.saveAndFlush(usuarioAtualizado);
    }
}