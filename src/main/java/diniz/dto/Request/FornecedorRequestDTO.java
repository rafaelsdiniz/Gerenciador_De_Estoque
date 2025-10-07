package diniz.dto.Request;

import jakarta.validation.constraints.NotBlank;

public class FornecedorRequestDTO {
    
    @NotBlank(message = "O nome do fornecedor é obrigatório")
    private String nome;

    @NotBlank(message = "O contato do fornecedor é obrigatório")
    private String contato;

    public FornecedorRequestDTO() {
    }

    public FornecedorRequestDTO(String nome, String contato) {
        this.nome = nome;
        this.contato = contato;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getContato() {
        return contato;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

}
