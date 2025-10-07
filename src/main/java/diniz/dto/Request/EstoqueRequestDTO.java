package diniz.dto.Request;

import diniz.model.Produto;
import jakarta.validation.constraints.NotBlank;

public class EstoqueRequestDTO {
    
    @jakarta.validation.constraints.NotNull(message = "O produto é obrigatório")
    private Produto produto;

    @jakarta.validation.constraints.NotNull(message = "A quantidade é obrigatória")
    private Integer quantidade;

    @NotBlank(message = "A localização do estoque é obrigatória")
    private String localizacao;

    public EstoqueRequestDTO() {
    }

    public EstoqueRequestDTO(Produto produto, Integer quantidade, String localizacao) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.localizacao = localizacao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    
}
