package diniz.resource;

import java.util.List;

import diniz.dto.Request.EstoqueRequestDTO;
import diniz.dto.Response.EstoqueReponseDTO;
import diniz.service.EstoqueService;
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

@Path("/estoques") // URL base do recurso
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstoqueResource {

    @Inject
    EstoqueService service;

    @POST
    public Response criarEstoque(EstoqueRequestDTO dto) {
        EstoqueReponseDTO estoqueSalvo = service.salvarEstoque(dto);
        return Response.status(Response.Status.CREATED)
                       .entity(estoqueSalvo)
                       .build();
    }

    @GET
    public List<EstoqueReponseDTO> listarEstoques() {
        return service.listarEstoques();
    }

    @GET
    @Path("/{id}")
    public Response buscarEstoquePorId(@PathParam("id") Long id) {
        EstoqueReponseDTO estoque = service.buscarEstoquePorId(id);
        if (estoque == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(estoque).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizarEstoque(@PathParam("id") Long id, EstoqueRequestDTO dto) {
        EstoqueReponseDTO estoqueAtualizado = service.atualizarEstoque(id, dto);
        if (estoqueAtualizado == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(estoqueAtualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletarEstoque(@PathParam("id") Long id) {
        boolean deletado = service.deletarEstoque(id);
        if (!deletado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
