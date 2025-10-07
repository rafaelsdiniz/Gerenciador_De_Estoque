package diniz.service;

import java.util.List;

import diniz.dto.Request.MovimentacaoEstoqueRequestDTO;
import diniz.dto.Response.MovimentacaoEstoqueResponseDTO;
import diniz.model.MovimentacaoEstoque;
import diniz.repository.MovimentacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class MovimentacaoEstoqueService {
    
    @Inject 
    MovimentacaoRepository repository;

    @Transactional
    public MovimentacaoEstoqueResponseDTO salvarMovimentacao(MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoque movimentacaoEstoque = new MovimentacaoEstoque();
        movimentacaoEstoque.setProduto(dto.getProduto());
        movimentacaoEstoque.setQuantidade(dto.getQuantidade());
        movimentacaoEstoque.setMovimentacao(dto.getMovimentacao());
        movimentacaoEstoque.setDataMovimentacao(dto.getDataMovimentacao());
        movimentacaoEstoque.setResponsavel(dto.getResponsavel());
        repository.persist(movimentacaoEstoque);

        return new MovimentacaoEstoqueResponseDTO(
            movimentacaoEstoque.getId(),
            movimentacaoEstoque.getProduto(),
            movimentacaoEstoque.getQuantidade(),
            movimentacaoEstoque.getMovimentacao(),
            movimentacaoEstoque.getDataMovimentacao().toString(),
            movimentacaoEstoque.getResponsavel()
        );
    }

    public List<MovimentacaoEstoqueResponseDTO> listarMovimentacoes() {
        List<MovimentacaoEstoque> movimentacoes = repository.listAll();
        return movimentacoes.stream()
            .map(movimentacao -> new MovimentacaoEstoqueResponseDTO(
                movimentacao.getId(),
                movimentacao.getProduto(),
                movimentacao.getQuantidade(),
                movimentacao.getMovimentacao(),
                movimentacao.getDataMovimentacao().toString(),
                movimentacao.getResponsavel()
            ))
            .toList();
    }

    public MovimentacaoEstoqueResponseDTO buscarMovimentacaoPorId(Long id) {
        MovimentacaoEstoque movimentacao = repository.findById(id);
        if (movimentacao == null) {
            return null;
        }
        return new MovimentacaoEstoqueResponseDTO(
            movimentacao.getId(),
            movimentacao.getProduto(),
            movimentacao.getQuantidade(),
            movimentacao.getMovimentacao(),
            movimentacao.getDataMovimentacao().toString(),
            movimentacao.getResponsavel()
        );
    }

    @Transactional
    public MovimentacaoEstoqueResponseDTO atualizarMovimentacao(Long id, MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoque movimentacao = repository.findById(id);
        if (movimentacao == null) {
            return null;
        }
        movimentacao.setProduto(dto.getProduto());
        movimentacao.setQuantidade(dto.getQuantidade());
        movimentacao.setMovimentacao(dto.getMovimentacao());
        movimentacao.setDataMovimentacao(dto.getDataMovimentacao());
        movimentacao.setResponsavel(dto.getResponsavel());
        repository.persist(movimentacao);
        return new MovimentacaoEstoqueResponseDTO(
            movimentacao.getId(),
            movimentacao.getProduto(),
            movimentacao.getQuantidade(),
            movimentacao.getMovimentacao(),
            movimentacao.getDataMovimentacao().toString(),
            movimentacao.getResponsavel()
        );
    }

    @Transactional
    public boolean deletarMovimentacao(Long id) {
        MovimentacaoEstoque movimentacao = repository.findById(id);
        if (movimentacao == null) {
            return false;
        }
        repository.delete(movimentacao);
        return true;
    }


}
