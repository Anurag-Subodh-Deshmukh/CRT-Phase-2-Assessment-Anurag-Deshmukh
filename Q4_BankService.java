// Q4 — BankService with @Transactional added
// -------------------------------------------
// Annotation added: @Transactional (from org.springframework.transaction.annotation)
//
// Why it is needed:
//   The method performs two separate save() calls.  Without @Transactional,
//   each save runs in its own transaction.  If the second save fails, the
//   first is already committed — money is debited but never credited.
//   @Transactional wraps both saves in ONE atomic unit of work; on any
//   exception the entire operation rolls back, keeping accounts consistent.

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BankService {

    @Autowired
    AccountRepository repo;

    @Transactional   // <-- annotation added here
    public void transfer(Long fromId, Long toId, double amount) {
        Account from = repo.findById(fromId).orElseThrow();
        Account to   = repo.findById(toId).orElseThrow();

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        repo.save(from);
        repo.save(to);
    }
}
