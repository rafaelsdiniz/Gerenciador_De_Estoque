package diniz.repository;

import diniz.model.MovimentacaoEstoque;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class MovimentacaoRepository implements PanacheRepository<MovimentacaoEstoque>{
    
}
