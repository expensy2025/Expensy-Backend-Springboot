package expensy.backendProgram.controllers;

import expensy.backendProgram.models.Transaction;
import expensy.backendProgram.serviceImplementations.TransactionServiceImplementation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
public class TransactionController {

    @Autowired
    TransactionServiceImplementation transactionServiceImplementation;

    @PostMapping("/addTransaction")
    public Object addTransaction(
            @RequestHeader("Authorization") String token,
            @RequestBody Transaction transaction
    ) {
        return transactionServiceImplementation.addTransaction(token, transaction);
    }

    @GetMapping("/getDashboard")
    public Object getDashboard(@RequestHeader("Authorization") String token) {
        return transactionServiceImplementation.getDashboard(token);
    }

    @GetMapping("getAllTransactions")
    public Object getAllTransactions(@RequestHeader("Authorization")String token){
        return transactionServiceImplementation.getAllTransactions(token);
    }
}