package ma.enset.bank_account_service.mappers;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;
import ma.enset.bank_account_service.entities.Compte;
import ma.enset.bank_account_service.enums.AccountType;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

// Plain unit test: no Spring context needed, so it runs in milliseconds
class CompteMapperTest {

    private final CompteMapper mapper = new CompteMapper();

    @Test
    void entityToResponseDtoCopiesEveryField() {
        Compte compte = Compte.builder()
                .id("abc").createdAt(LocalDate.of(2026, 1, 15))
                .balance(1200.0).currency("MAD").type(AccountType.CURRENT_ACCOUNT)
                .build();

        CompteResponseDTO dto = mapper.fromCompte(compte);

        assertThat(dto).usingRecursiveComparison().isEqualTo(compte);
    }

    @Test
    void requestDtoToEntityLeavesIdAndDateEmpty() {
        CompteRequestDTO request = CompteRequestDTO.builder()
                .balance(500.0).currency("EUR").type(AccountType.SAVING_ACCOUNT)
                .build();

        Compte compte = mapper.fromCompteRequestDTO(request);

        assertThat(compte.getBalance()).isEqualTo(500.0);
        assertThat(compte.getCurrency()).isEqualTo("EUR");
        assertThat(compte.getType()).isEqualTo(AccountType.SAVING_ACCOUNT);
        assertThat(compte.getId()).isNull();
        assertThat(compte.getCreatedAt()).isNull();
    }
}
