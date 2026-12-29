package ma.enset.billing_service.web;

import ma.enset.billing_service.entities.Bill;
import ma.enset.billing_service.services.BillService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/bills")
public class BillRestController {

    private final BillService billService;

    public BillRestController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping
    public List<Bill> bills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill bill(@PathVariable Long id) {
        try {
            return billService.getFullBill(id);
        } catch (NoSuchElementException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
