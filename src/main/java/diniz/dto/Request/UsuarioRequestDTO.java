package diniz.dto.Request;
import diniz.model.enums.TipoUsuario;
import jakarta.validation.constraints.NotBlank;

public class UsuarioRequestDTO {
    
    @NotBlank(message = "O nome do usuário é obrigatório")
    private String nome;

    @NotBlank(message = "O email do usuário é obrigatório")
    private String email;

    @NotBlank(message = "A senha do usuário é obrigatória")
    private String senha;

    @jakarta.validation.constraints.NotNull(message = "O tipo do usuário é obrigatório")
    private TipoUsuario tipoUsuario;

    public UsuarioRequestDTO() {
    }

    public UsuarioRequestDTO(String nome, String email, String senha, TipoUsuario tipoUsuario) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.tipoUsuario = tipoUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}
