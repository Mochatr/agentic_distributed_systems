package ma.enset.bank_account_service.web;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;
import ma.enset.bank_account_service.services.CompteService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

// GraphQL entry point: method names match the fields of Query and Mutation in schema.graphqls.
// It reuses the same CompteService as the REST controller, so no business logic is duplicated.
@Controller
public class CompteGraphQLController {

    private final CompteService compteService;

    public CompteGraphQLController(CompteService compteService) {
        this.compteService = compteService;
    }

    @QueryMapping
    public List<CompteResponseDTO> comptes() {
        return compteService.listComptes();
    }

    @QueryMapping
    public CompteResponseDTO compteById(@Argument String id) {
        return compteService.getCompte(id);
    }

    @MutationMapping
    public CompteResponseDTO addCompte(@Argument CompteRequestDTO compte) {
        return compteService.addCompte(compte);
    }

    @MutationMapping
    public CompteResponseDTO updateCompte(@Argument String id, @Argument CompteRequestDTO compte) {
        return compteService.updateCompte(id, compte);
    }

    @MutationMapping
    public Boolean deleteCompte(@Argument String id) {
        compteService.deleteCompte(id);
        return true;
    }
}
