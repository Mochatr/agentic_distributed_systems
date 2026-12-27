package ma.enset.bank_account_service.repositories;

import ma.enset.bank_account_service.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<entity type, id type>: Spring Data generates the implementation at startup
public interface CompteRepository extends JpaRepository<Compte, String> {
}
