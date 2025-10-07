package diniz.service;

import java.util.List;

import diniz.dto.Request.FornecedorRequestDTO;
import diniz.dto.Response.FornecedorResponseDTO;
import diniz.repository.FornecedorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class FornecedorService {
    
    @Inject
    FornecedorRepository repository;

    @Transactional
    public FornecedorResponseDTO salvarFornecedor(FornecedorRequestDTO dto) {
        diniz.model.Fornecedor fornecedor = new diniz.model.Fornecedor();
        fornecedor.setNome(dto.getNome());
        fornecedor.setContato(dto.getContato());
        repository.persist(fornecedor);

        return new FornecedorResponseDTO(
            fornecedor.getId(),
            fornecedor.getNome(),
            fornecedor.getContato()
        );
    }

    public List<FornecedorResponseDTO> listarFornecedores() {
        List<diniz.model.Fornecedor> fornecedores = repository.listAll();
        return fornecedores.stream()
            .map(fornecedor -> new FornecedorResponseDTO(
                fornecedor.getId(),
                fornecedor.getNome(),
                fornecedor.getContato()
            ))
            .toList();
    }

    public FornecedorResponseDTO buscarFornecedorPorId(Long id) {
        diniz.model.Fornecedor fornecedor = repository.findById(id);
        if (fornecedor == null) {
            return null;
        }
        return new FornecedorResponseDTO(
            fornecedor.getId(),
            fornecedor.getNome(),
            fornecedor.getContato()
        );
    }

    @Transactional
    public FornecedorResponseDTO atualizarFornecedor(Long id, FornecedorRequestDTO dto) {
        diniz.model.Fornecedor fornecedor = repository.findById(id);
        if (fornecedor == null) {
            return null;
        }
        fornecedor.setNome(dto.getNome());
        fornecedor.setContato(dto.getContato());
        repository.persist(fornecedor);
        return new FornecedorResponseDTO(
            fornecedor.getId(),
            fornecedor.getNome(),
            fornecedor.getContato()
        );
    }

    @Transactional
    public boolean deletarFornecedor(Long id) {
        diniz.model.Fornecedor fornecedor = repository.findById(id);
        if (fornecedor == null) {
            return false;
        }
        repository.delete(fornecedor);
        return true;
    }
}
