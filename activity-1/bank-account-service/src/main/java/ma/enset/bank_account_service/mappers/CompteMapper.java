package ma.enset.bank_account_service.mappers;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;
import ma.enset.bank_account_service.entities.Compte;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

// Converts between the JPA entity and the API DTOs. ModelMapper copies fields that have the same name.
@Component
public class CompteMapper {

    private final ModelMapper modelMapper = new ModelMapper();

    public CompteResponseDTO fromCompte(Compte compte) {
        return modelMapper.map(compte, CompteResponseDTO.class);
    }

    public Compte fromCompteRequestDTO(CompteRequestDTO request) {
        return modelMapper.map(request, Compte.class);
    }
}
