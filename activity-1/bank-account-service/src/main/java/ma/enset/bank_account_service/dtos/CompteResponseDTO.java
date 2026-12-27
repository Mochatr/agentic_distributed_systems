package ma.enset.bank_account_service.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.bank_account_service.enums.AccountType;

import java.time.LocalDate;

// What a client receives: the API's view of an account, independent of the JPA entity
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CompteResponseDTO {
    private String id;
    private LocalDate createdAt;
    private Double balance;
    private String currency;
    private AccountType type;
}
