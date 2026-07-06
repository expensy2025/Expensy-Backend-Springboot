package expensy.backendProgram.repository;

import expensy.backendProgram.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    List<Transaction> findByEmailOrderByDateDesc(String email);
}
