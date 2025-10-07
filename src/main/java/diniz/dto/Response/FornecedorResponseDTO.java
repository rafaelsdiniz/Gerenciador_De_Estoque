package diniz.dto.Response;

public class FornecedorResponseDTO {
    
    private Long id;
    private String nome;
    private String contato;

    public FornecedorResponseDTO() {
    }

    public FornecedorResponseDTO(Long id, String nome, String contato) {
        this.id = id;
        this.nome = nome;
        this.contato = contato;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
