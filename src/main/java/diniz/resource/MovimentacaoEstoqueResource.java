package diniz.resource;

import java.util.List;

import diniz.dto.Request.MovimentacaoEstoqueRequestDTO;
import diniz.dto.Response.MovimentacaoEstoqueResponseDTO;
import diniz.service.MovimentacaoEstoqueService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/movimentacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MovimentacaoEstoqueResource {

    @Inject
    MovimentacaoEstoqueService service;

    @POST
    public Response criarMovimentacao(MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoqueResponseDTO movimentacaoSalva = service.salvarMovimentacao(dto);
        return Response.status(Response.Status.CREATED)
                       .entity(movimentacaoSalva)
                       .build();
    }

    @GET
    public List<MovimentacaoEstoqueResponseDTO> listarMovimentacoes() {
        return service.listarMovimentacoes();
    }

    @GET
    @Path("/{id}")
    public Response buscarMovimentacaoPorId(@PathParam("id") Long id) {
        MovimentacaoEstoqueResponseDTO movimentacao = service.buscarMovimentacaoPorId(id);
        if (movimentacao == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(movimentacao).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizarMovimentacao(@PathParam("id") Long id, MovimentacaoEstoqueRequestDTO dto) {
        MovimentacaoEstoqueResponseDTO movimentacaoAtualizada = service.atualizarMovimentacao(id, dto);
        if (movimentacaoAtualizada == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(movimentacaoAtualizada).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletarMovimentacao(@PathParam("id") Long id) {
        boolean deletado = service.deletarMovimentacao(id);
        if (!deletado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build(); 
    }
}
