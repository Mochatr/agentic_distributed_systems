package ma.enset.bank_account_service.services;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;
import ma.enset.bank_account_service.entities.Compte;
import ma.enset.bank_account_service.enums.AccountType;
import ma.enset.bank_account_service.exceptions.AccountNotFoundException;
import ma.enset.bank_account_service.mappers.CompteMapper;
import ma.enset.bank_account_service.repositories.CompteRepository;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

// Unit test of the business layer: the repository is a Mockito mock, so no database is involved
class CompteServiceImplTest {

    private final CompteRepository repository = mock(CompteRepository.class);
    private final CompteServiceImpl service = new CompteServiceImpl(repository, new CompteMapper());

    @Test
    void addCompteSetsTodayAsCreationDate() {
        when(repository.save(any(Compte.class))).thenAnswer(inv -> {
            Compte c = inv.getArgument(0);
            c.setId("generated-id");
            return c;
        });

        CompteResponseDTO dto = service.addCompte(CompteRequestDTO.builder()
                .balance(800.0).currency("MAD").type(AccountType.CURRENT_ACCOUNT).build());

        assertThat(dto.getId()).isEqualTo("generated-id");
        assertThat(dto.getCreatedAt()).isEqualTo(LocalDate.now());
        assertThat(dto.getBalance()).isEqualTo(800.0);
    }

    @Test
    void updateCompteChangesOnlyTheFieldsSent() {
        Compte existing = Compte.builder().id("x").balance(100.0).currency("MAD")
                .type(AccountType.SAVING_ACCOUNT).createdAt(LocalDate.of(2026, 1, 1)).build();
        when(repository.findById("x")).thenReturn(Optional.of(existing));
        when(repository.save(any(Compte.class))).thenAnswer(inv -> inv.getArgument(0));

        CompteResponseDTO dto = service.updateCompte("x", CompteRequestDTO.builder().balance(999.0).build());

        assertThat(dto.getBalance()).isEqualTo(999.0);
        assertThat(dto.getCurrency()).isEqualTo("MAD");
        assertThat(dto.getType()).isEqualTo(AccountType.SAVING_ACCOUNT);
    }

    @Test
    void getCompteThrowsWhenTheAccountDoesNotExist() {
        when(repository.findById("missing")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.getCompte("missing"))
                .isInstanceOf(AccountNotFoundException.class)
                .hasMessageContaining("missing");
    }
}
