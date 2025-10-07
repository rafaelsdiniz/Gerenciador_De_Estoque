package diniz.service;

import diniz.dto.Request.UsuarioRequestDTO;
import diniz.dto.Response.UsuarioResponseDTO;
import diniz.model.Usuario;
import diniz.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UsuarioService {
    
    @Inject
    UsuarioRepository repository;

    @Transactional
    public UsuarioResponseDTO salvarUsuario(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());
        usuario.setTipo(dto.getTipoUsuario());
        repository.persist(usuario);

        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getSenha(),
            usuario.getTipo()
        );
    }

    @Transactional
    public UsuarioResponseDTO atualizarUsuario(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = repository.findById(id);
        if (usuario == null) return null;

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());
        usuario.setSenha(dto.getSenha());
        usuario.setTipo(dto.getTipoUsuario());
        repository.persist(usuario);

        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getSenha(),
            usuario.getTipo()
        );
    }

    public UsuarioResponseDTO buscarUsuarioPorId(Long id) {
        Usuario usuario = repository.findById(id);
        if (usuario == null) return null;

        return new UsuarioResponseDTO(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getSenha(),
            usuario.getTipo()
        );
    }

    public boolean deletarUsuario(Long id) {
        Usuario usuario = repository.findById(id);
        if (usuario == null) return false;

        repository.delete(usuario);
        return true;
    }

    public java.util.List<UsuarioResponseDTO> listarUsuarios() {
        return repository.listAll().stream()
            .map(u -> new UsuarioResponseDTO(
                u.getId(),
                u.getNome(),
                u.getEmail(),
                u.getSenha(),
                u.getTipo()
            ))
            .toList();
    }
}
