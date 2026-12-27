package ma.enset.bank_account_service;

import ma.enset.bank_account_service.entities.Compte;
import ma.enset.bank_account_service.enums.AccountType;
import ma.enset.bank_account_service.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
public class BankAccountServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BankAccountServiceApplication.class, args);
	}

	// Runs once at startup: inserts sample accounts, then reads them back (step 4: test the DAO layer)
	@Bean
	CommandLineRunner start(CompteRepository compteRepository) {
		return args -> {
			for (int i = 0; i < 10; i++) {
				Compte compte = Compte.builder()
						.createdAt(LocalDate.now())
						.balance(10000 + Math.random() * 90000)
						.currency("MAD")
						.type(Math.random() > 0.5 ? AccountType.CURRENT_ACCOUNT : AccountType.SAVING_ACCOUNT)
						.build();
				compteRepository.save(compte);
			}
			compteRepository.findAll().forEach(System.out::println);
		};
	}

}
