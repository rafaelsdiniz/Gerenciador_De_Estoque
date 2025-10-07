package diniz.resource;

import java.util.List;

import diniz.dto.Request.ProdutoRequestDTO;
import diniz.dto.Response.ProdutoResponseDTO;
import diniz.service.ProdutoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoResource {

    @Inject
    ProdutoService service;

    @POST
    public Response criarProduto(ProdutoRequestDTO dto) {
        ProdutoResponseDTO produtoSalvo = service.salvarProduto(dto);
        return Response.status(Response.Status.CREATED)
                    .entity(produtoSalvo)
                    .build();
    }


    @GET
    public List<ProdutoResponseDTO> listarProdutos() {
        return service.listarProdutos();
    }

    @GET
    @Path("/{id}")
    public Response buscarProdutoPorId(@PathParam("id") Long id) {
        ProdutoResponseDTO produto = service.buscarProdutoPorId(id);
        if (produto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(produto).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizarProduto(@PathParam("id") Long id, ProdutoRequestDTO dto) {
        ProdutoResponseDTO produtoAtualizado = service.atualizarProduto(id, dto);
        if (produtoAtualizado == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(produtoAtualizado).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletarProduto(@PathParam("id") Long id) {
        boolean deletado = service.deletarProduto(id);
        if (!deletado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
