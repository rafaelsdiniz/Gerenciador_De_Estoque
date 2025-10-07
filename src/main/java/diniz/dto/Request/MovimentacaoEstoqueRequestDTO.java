package diniz.dto.Request;

import java.time.LocalDateTime;

import diniz.model.Produto;
import diniz.model.Usuario;
import diniz.model.enums.Movimentacao;



public class MovimentacaoEstoqueRequestDTO {
    
    @jakarta.validation.constraints.NotNull(message = "O produto é obrigatório")
    private Produto produto;

    @jakarta.validation.constraints.NotNull(message = "A quantidade é obrigatória")
    private Integer quantidade;

    @jakarta.validation.constraints.NotNull(message = "O tipo de movimentação é obrigatório")
    private Movimentacao movimentacao;

    @jakarta.validation.constraints.NotNull(message = "A data da movimentação é obrigatória")
    private LocalDateTime dataMovimentacao;

    @jakarta.validation.constraints.NotNull(message = "O responsável pela movimentação é obrigatório")
    private Usuario responsavel;

    public MovimentacaoEstoqueRequestDTO() {
    }

    public MovimentacaoEstoqueRequestDTO(Produto produto, Integer quantidade, Movimentacao movimentacao,
            LocalDateTime dataMovimentacao, Usuario responsavel) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.movimentacao = movimentacao;
        this.dataMovimentacao = dataMovimentacao;
        this.responsavel = responsavel;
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

    public Movimentacao getMovimentacao() {
        return movimentacao;
    }

    public void setMovimentacao(Movimentacao movimentacao) {
        this.movimentacao = movimentacao;
    }

    public LocalDateTime getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(LocalDateTime dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Usuario responsavel) {
        this.responsavel = responsavel;
    }

    
}
