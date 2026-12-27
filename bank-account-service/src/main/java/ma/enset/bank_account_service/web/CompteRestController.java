package ma.enset.bank_account_service.web;

import ma.enset.bank_account_service.dtos.CompteRequestDTO;
import ma.enset.bank_account_service.dtos.CompteResponseDTO;
import ma.enset.bank_account_service.services.CompteService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Web layer only: HTTP in and out, in DTOs. Business rules live in CompteService.
@RestController
@RequestMapping("/api/comptes")
public class CompteRestController {

    private final CompteService compteService;

    public CompteRestController(CompteService compteService) {
        this.compteService = compteService;
    }

    @GetMapping
    public List<CompteResponseDTO> comptes() {
        return compteService.listComptes();
    }

    @GetMapping("/{id}")
    public CompteResponseDTO compte(@PathVariable String id) {
        return compteService.getCompte(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompteResponseDTO save(@RequestBody CompteRequestDTO request) {
        return compteService.addCompte(request);
    }

    @PutMapping("/{id}")
    public CompteResponseDTO update(@PathVariable String id, @RequestBody CompteRequestDTO request) {
        return compteService.updateCompte(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable String id) {
        compteService.deleteCompte(id);
    }
}
