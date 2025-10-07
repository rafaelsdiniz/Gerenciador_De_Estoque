package diniz.dto.Response;

import diniz.model.Produto;

public class EstoqueReponseDTO {
    
    private Long id;
    private Produto produto;
    private Integer quantidade;
    private String localizacao;

    public EstoqueReponseDTO() {
    }

    public EstoqueReponseDTO(Long id, Produto produto, Integer quantidade, String localizacao) {
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.localizacao = localizacao;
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

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

}
