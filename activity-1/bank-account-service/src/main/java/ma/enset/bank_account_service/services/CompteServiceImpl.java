package ma.enset.bank_account_service.services;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;
import ma.enset.bank_account_service.entities.Compte;
import ma.enset.bank_account_service.exceptions.AccountNotFoundException;
import ma.enset.bank_account_service.mappers.CompteMapper;
import ma.enset.bank_account_service.repositories.CompteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

// @Transactional: each public method runs in one database transaction (all-or-nothing)
@Service
@Transactional
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    public CompteServiceImpl(CompteRepository compteRepository, CompteMapper compteMapper) {
        this.compteRepository = compteRepository;
        this.compteMapper = compteMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompteResponseDTO> listComptes() {
        return compteRepository.findAll().stream().map(compteMapper::fromCompte).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CompteResponseDTO getCompte(String id) {
        return compteMapper.fromCompte(findOrThrow(id));
    }

    @Override
    public CompteResponseDTO addCompte(CompteRequestDTO request) {
        Compte compte = compteMapper.fromCompteRequestDTO(request);
        compte.setCreatedAt(LocalDate.now());
        return compteMapper.fromCompte(compteRepository.save(compte));
    }

    // Partial update: only the fields present in the request are changed
    @Override
    public CompteResponseDTO updateCompte(String id, CompteRequestDTO request) {
        Compte compte = findOrThrow(id);
        if (request.getBalance() != null) compte.setBalance(request.getBalance());
        if (request.getCurrency() != null) compte.setCurrency(request.getCurrency());
        if (request.getType() != null) compte.setType(request.getType());
        return compteMapper.fromCompte(compteRepository.save(compte));
    }

    @Override
    public void deleteCompte(String id) {
        compteRepository.delete(findOrThrow(id));
    }

    private Compte findOrThrow(String id) {
        return compteRepository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    }
}
