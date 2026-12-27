package ma.enset.bank_account_service.repositories;

import ma.enset.bank_account_service.entities.Compte;
import ma.enset.bank_account_service.enums.AccountType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

// JpaRepository<entity type, id type>: Spring Data generates the implementation at startup.
// @RepositoryRestResource: Spring Data REST also exposes it as a REST API at /comptes.
@RepositoryRestResource
public interface CompteRepository extends JpaRepository<Compte, String> {

    // Query derived from the method name; exposed at /comptes/search/byType?type=...
    @RestResource(path = "byType")
    List<Compte> findByType(@Param("type") AccountType type);
}
