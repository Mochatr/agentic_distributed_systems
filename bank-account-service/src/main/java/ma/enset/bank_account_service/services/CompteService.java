package ma.enset.bank_account_service.services;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;

import java.util.List;

// The contract of the business layer: controllers depend on this interface, not on the implementation
public interface CompteService {
    List<CompteResponseDTO> listComptes();
    CompteResponseDTO getCompte(String id);
    CompteResponseDTO addCompte(CompteRequestDTO request);
    CompteResponseDTO updateCompte(String id, CompteRequestDTO request);
    void deleteCompte(String id);
}
