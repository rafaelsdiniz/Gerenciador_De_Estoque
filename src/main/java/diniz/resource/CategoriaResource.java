package diniz.resource;

import java.util.List;

import diniz.dto.Request.CategoriaRequestDTO;
import diniz.dto.Response.CategoriaResponseDTO;
import diniz.service.CategoriaService;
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

@Path("/categorias") 
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoriaResource {

    @Inject
    CategoriaService service;

    @POST
    public Response criarCategoria(CategoriaRequestDTO dto) {
        CategoriaResponseDTO categoriaSalva = service.salvarCategoria(dto);
        return Response.status(Response.Status.CREATED)
                       .entity(categoriaSalva)
                       .build();
    }

    @GET
    public List<CategoriaResponseDTO> listarCategorias() {
        return service.listarCategorias();
    }

    @GET
    @Path("/{id}")
    public Response buscarCategoriaPorId(@PathParam("id") Long id) {
        CategoriaResponseDTO categoria = service.buscarCategoriaPorId(id);
        if (categoria == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(categoria).build();
    }

    @PUT
    @Path("/{id}")
    public Response atualizarCategoria(@PathParam("id") Long id, CategoriaRequestDTO dto) {
        CategoriaResponseDTO categoriaAtualizada = service.atualizarCategoria(id, dto);
        if (categoriaAtualizada == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(categoriaAtualizada).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deletarCategoria(@PathParam("id") Long id) {
        boolean deletado = service.deletarCategoria(id);
        if (!deletado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build(); 
    }
}
