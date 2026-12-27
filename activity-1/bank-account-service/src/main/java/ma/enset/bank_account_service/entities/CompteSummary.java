package ma.enset.bank_account_service.entities;

import ma.enset.bank_account_service.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

// Projection: returns only these fields. Use it with /comptes?projection=summary
@Projection(name = "summary", types = Compte.class)
public interface CompteSummary {
    String getId();
    Double getBalance();
    AccountType getType();
}
