package ma.enset.bank_account_service.exceptions;

// Business exception thrown by the service layer; translated to HTTP 404 by the web layer
public class AccountNotFoundException extends RuntimeException {
    public AccountNotFoundException(String id) {
        super("Compte " + id + " not found");
    }
}
