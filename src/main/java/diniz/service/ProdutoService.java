package diniz.service;

import java.util.List;

import diniz.dto.Request.ProdutoRequestDTO;
import diniz.dto.Response.ProdutoResponseDTO;
import diniz.model.Produto;
import diniz.repository.ProdutoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ProdutoService {
    
    @Inject
    ProdutoRepository repository;

    @Transactional 
    public ProdutoResponseDTO salvarProduto(ProdutoRequestDTO dto) {
        Produto produto = new Produto();
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setCategoria(dto.getCategoria());
        produto.setFornecedor(dto.getFornecedor());
        repository.persist(produto);

        return new ProdutoResponseDTO(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getCategoria(),
            produto.getFornecedor()
        );
    }

    public List<ProdutoResponseDTO> listarProdutos() {
        List<Produto> produtos = repository.listAll();
        return produtos.stream()
            .map(produto -> new ProdutoResponseDTO(
                produto.getId(),
                produto.getNome(),
                produto.getDescricao(),
                produto.getPreco(),
                produto.getCategoria(),
                produto.getFornecedor()
            ))
            .toList();
    }

    public ProdutoResponseDTO buscarProdutoPorId(Long id) {
        Produto produto = repository.findById(id);
        if (produto == null) {
            return null;
        }
        return new ProdutoResponseDTO(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getCategoria(),
            produto.getFornecedor()
        );
    }

    @Transactional
    public ProdutoResponseDTO atualizarProduto(Long id, ProdutoRequestDTO dto) {
        Produto produto = repository.findById(id);
        if (produto == null) {
            return null;
        }
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setCategoria(dto.getCategoria());
        produto.setFornecedor(dto.getFornecedor());
        repository.persist(produto);
        return new ProdutoResponseDTO(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getCategoria(),
            produto.getFornecedor()
        );
    }

    @Transactional
    public boolean deletarProduto(Long id) {
        Produto produto = repository.findById(id);
        if (produto == null) {
            return false;
        }
        repository.delete(produto);
        return true;
    }

}
