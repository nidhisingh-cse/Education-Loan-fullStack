package education_loan_fullstack.demo;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin("*")
public class LoanController {

	@Autowired
	private LoanRepository repository;
	
	@PostMapping
	public Loan applyLoan(@RequestBody Loan loan) {
		if (loan.getMarks() >= 60) {
			double total = loan.getLoanAmount() + (loan.getLoanAmount() * 0.08);
			loan.setTotalPayable(total);
			loan.setStatus("APPROVED");
		} else {
			loan.setTotalPayable(0);
			loan.setStatus("REJECTED");
		}
		return repository.save(loan);
	}
	
	@GetMapping
	public List<Loan> getAllLoans() {
		return repository.findAll();
	}
}
