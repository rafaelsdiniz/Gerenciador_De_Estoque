package diniz.dto.Response;

import diniz.model.Produto;
import diniz.model.Usuario;
import diniz.model.enums.Movimentacao;

public class MovimentacaoEstoqueResponseDTO {
    
    private Long id;
    private Produto produto;
    private Integer quantidade;
    private Movimentacao movimentacao;
    private String dataMovimentacao;
    private Usuario responsavel;

    public MovimentacaoEstoqueResponseDTO() {
    }

    public MovimentacaoEstoqueResponseDTO(Long id, Produto produto, Integer quantidade, Movimentacao movimentacao,
            String dataMovimentacao, Usuario responsavel) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.movimentacao = movimentacao;
        this.dataMovimentacao = dataMovimentacao;
        this.responsavel = responsavel;
    }

    public Long getId() {
        return id;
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

    public String getDataMovimentacao() {
        return dataMovimentacao;
    }

    public void setDataMovimentacao(String dataMovimentacao) {
        this.dataMovimentacao = dataMovimentacao;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Usuario responsavel) {
        this.responsavel = responsavel;
    }
}
