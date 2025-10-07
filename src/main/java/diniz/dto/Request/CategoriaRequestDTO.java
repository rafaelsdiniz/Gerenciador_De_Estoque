package diniz.dto.Request;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public class CategoriaRequestDTO {
    
    @NotBlank(message = "O nome da categoria é obrigatório")
    private String nome;

    @NotBlank(message = "A descrição da categoria é obrigatória")
    private String descricao;

    public CategoriaRequestDTO() {
    }

    public CategoriaRequestDTO(String nome, String descricao, List<ProdutoRequestDTO> produtos) {
        this.nome = nome;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


}
