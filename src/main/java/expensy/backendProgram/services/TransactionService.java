package expensy.backendProgram.services;

import expensy.backendProgram.models.Transaction;
import org.springframework.stereotype.Service;

@Service
public interface TransactionService
{
    public Object addTransaction(Transaction transaction);
    public Object getDashboard(String token);
    public Object getAllTransactions(String token);
}
