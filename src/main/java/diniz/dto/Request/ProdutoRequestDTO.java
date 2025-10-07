package diniz.dto.Request;

import java.math.BigDecimal;

import diniz.model.Categoria;
import diniz.model.Fornecedor;
import jakarta.validation.constraints.NotBlank;


public class ProdutoRequestDTO {
    
    @NotBlank(message = "O nome do produto é obrigatório")
    private String nome;

    @NotBlank(message = "A descrição do produto é obrigatória")
    private String descricao;

    @jakarta.validation.constraints.NotNull(message = "O preço do produto é obrigatório")
    private BigDecimal preco;

    @jakarta.validation.constraints.NotNull(message = "A categoria do produto é obrigatória")
    private Categoria categoria;

    @jakarta.validation.constraints.NotNull(message = "O fornecedor do produto é obrigatório")
    private Fornecedor fornecedor;

    public ProdutoRequestDTO() {
    }

    public ProdutoRequestDTO(String nome, String descricao, BigDecimal preco, Categoria categoria, Fornecedor fornecedor) {
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.categoria = categoria;
        this.fornecedor = fornecedor;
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

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    
}
