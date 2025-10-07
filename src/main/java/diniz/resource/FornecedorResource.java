package diniz.resource;

import java.util.List;

import diniz.dto.Request.FornecedorRequestDTO;
import diniz.dto.Response.FornecedorResponseDTO;
import diniz.service.FornecedorService;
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

@Path("/fornecedores")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FornecedorResource {

    @Inject
    FornecedorService service;

    @POST
    public Response criarFornecedor(FornecedorRequestDTO dto) {
        FornecedorResponseDTO fornecedorSalvo = service.salvarFornecedor(dto);
        return Response.status(Response.Status.CREATED)
                       .entity(fornecedorSalvo)
                       .build();
    }

    @GET
    public List<FornecedorResponseDTO> listarFornecedores() {
        return service.listarFornecedores();
    }

    @GET
    @Path("/{id}")
    public Response buscarFornecedorPorId(@PathParam("id") Long id) {
        FornecedorResponseDTO fornecedor = service.buscarFornecedorPorId(id);
        if (fornecedor == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(fornecedor).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizarFornecedor(@PathParam("id") Long id, FornecedorRequestDTO dto) {
        FornecedorResponseDTO fornecedorAtualizado = service.atualizarFornecedor(id, dto);
        if (fornecedorAtualizado == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(fornecedorAtualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletarFornecedor(@PathParam("id") Long id) {
        boolean deletado = service.deletarFornecedor(id);
        if (!deletado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
