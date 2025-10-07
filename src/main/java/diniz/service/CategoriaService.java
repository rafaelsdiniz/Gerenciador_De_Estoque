package diniz.service;

import java.util.List;

import diniz.dto.Request.CategoriaRequestDTO;
import diniz.dto.Response.CategoriaResponseDTO;
import diniz.model.Categoria;
import diniz.repository.CategoriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class CategoriaService {
    
    @Inject 
    CategoriaRepository repository;

    @Transactional
    public CategoriaResponseDTO salvarCategoria(CategoriaRequestDTO dto) {
        Categoria categoria = new diniz.model.Categoria();
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
        repository.persist(categoria);

        return new CategoriaResponseDTO(
            categoria.getId(),
            categoria.getNome(),
            categoria.getDescricao()
        );
    }

    public List<CategoriaResponseDTO> listarCategorias() {
        List<Categoria> categorias = repository.listAll();
        return categorias.stream()
            .map(categoria -> new CategoriaResponseDTO(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
            ))
            .toList();
    }

    public CategoriaResponseDTO buscarCategoriaPorId(Long id) {
        Categoria categoria = repository.findById(id);
        if (categoria == null) {
            return null;
        }
        return new CategoriaResponseDTO(
            categoria.getId(),
            categoria.getNome(),
            categoria.getDescricao()
        );
    }

    @Transactional
    public CategoriaResponseDTO atualizarCategoria(Long id, CategoriaRequestDTO dto) {
        Categoria categoria = repository.findById(id);
        if (categoria == null) {
            return null;
        }
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
        repository.persist(categoria);

        return new CategoriaResponseDTO(
            categoria.getId(),
            categoria.getNome(),
            categoria.getDescricao()
        );
    }

    @Transactional
    public boolean deletarCategoria(Long id) {
        Categoria categoria = repository.findById(id);
        if (categoria == null) {
            return false;
        }
        repository.delete(categoria);
        return true;
    }

}
