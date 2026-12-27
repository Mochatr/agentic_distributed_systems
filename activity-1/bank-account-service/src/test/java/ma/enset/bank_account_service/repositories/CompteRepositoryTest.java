package ma.enset.bank_account_service.repositories;

import ma.enset.bank_account_service.entities.Compte;
import ma.enset.bank_account_service.enums.AccountType;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

// Starts only the JPA layer with an in-memory database, then rolls back after each test
@DataJpaTest
class CompteRepositoryTest {

    @Autowired
    private CompteRepository compteRepository;

    @Test
    void saveGeneratesUuidAndFindByIdReturnsTheAccount() {
        Compte saved = compteRepository.save(Compte.builder()
                .createdAt(LocalDate.now())
                .balance(5000.0)
                .currency("MAD")
                .type(AccountType.SAVING_ACCOUNT)
                .build());

        assertThat(saved.getId()).isNotNull().hasSize(36);
        assertThat(compteRepository.findById(saved.getId()))
                .get()
                .extracting(Compte::getBalance, Compte::getType)
                .containsExactly(5000.0, AccountType.SAVING_ACCOUNT);
    }
}
