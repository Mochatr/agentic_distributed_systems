package ma.enset.bank_account_service.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.enset.bank_account_service.enums.AccountType;

// What a client sends to create or update an account: no id and no creation date (the server sets them)
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class CompteRequestDTO {
    private Double balance;
    private String currency;
    private AccountType type;
}
