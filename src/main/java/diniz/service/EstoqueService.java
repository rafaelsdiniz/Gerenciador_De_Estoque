package diniz.service;

import java.util.List;

import diniz.dto.Request.EstoqueRequestDTO;
import diniz.dto.Response.EstoqueReponseDTO;
import diniz.model.Estoque;
import diniz.repository.EstoqueRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EstoqueService {
    
    @Inject
    EstoqueRepository repository;

    @Transactional
    public EstoqueReponseDTO salvarEstoque(EstoqueRequestDTO dto) {
        Estoque estoque = new diniz.model.Estoque();
        estoque.setProduto(dto.getProduto());
        estoque.setQuantidade(dto.getQuantidade());
        estoque.setLocalizacao(dto.getLocalizacao());
        repository.persist(estoque);

        return new EstoqueReponseDTO(
            estoque.getId(),
            estoque.getProduto(),
            estoque.getQuantidade(),
            estoque.getLocalizacao()
        );
    }

    public List<EstoqueReponseDTO> listarEstoques() {
        List<Estoque> estoques = repository.listAll();
        return estoques.stream()
            .map(estoque -> new EstoqueReponseDTO(
                estoque.getId(),
                estoque.getProduto(),
                estoque.getQuantidade(),
                estoque.getLocalizacao()
            ))
            .toList();
    }

    public EstoqueReponseDTO buscarEstoquePorId(Long id) {
        Estoque estoque = repository.findById(id);
        if (estoque == null) {
            return null;
        }
        return new EstoqueReponseDTO(
            estoque.getId(),
            estoque.getProduto(),
            estoque.getQuantidade(),
            estoque.getLocalizacao()
        );
    }

    @Transactional
    public EstoqueReponseDTO atualizarEstoque(Long id, EstoqueRequestDTO dto) {
        Estoque estoque = repository.findById(id);
        if (estoque == null) {
            return null;
        }
        estoque.setProduto(dto.getProduto());
        estoque.setQuantidade(dto.getQuantidade());
        estoque.setLocalizacao(dto.getLocalizacao());
        repository.persist(estoque);

        return new EstoqueReponseDTO(
            estoque.getId(),
            estoque.getProduto(),
            estoque.getQuantidade(),
            estoque.getLocalizacao()
        );
    }

    @Transactional
    public boolean deletarEstoque(Long id) {
        Estoque estoque = repository.findById(id);
        if (estoque == null) {
            return false;
        }
        repository.delete(estoque);
        return true;
    }
}
