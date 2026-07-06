package expensy.backendProgram.serviceImplementations;

import expensy.backendProgram.models.Transaction;
import expensy.backendProgram.models.User;
import expensy.backendProgram.repository.TransactionRepository;
import expensy.backendProgram.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionServiceImplementation {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    public Object getDashboard(String token) {
        Map<String, Object> response = new HashMap<>();

        try {
            String jwt = token.replace("Bearer ", "");
            String email = jwtService.extractEmail(jwt);

            User user = userRepository.findByEmail(email);

            if (user == null) {
                response.put("code", 404);
                response.put("response", "User not found");
                return response;
            }

            List<Transaction> transactions =
                    transactionRepository.findByEmailOrderByDateDesc(email);

            Map<String, Object> userStats = new HashMap<>();
            userStats.put("name", user.getName());
            userStats.put("email", user.getEmail());
            userStats.put("totalBalance", user.getTotalBalance() == null ? 0L : user.getTotalBalance());
            userStats.put("income", user.getIncome() == null ? 0L : user.getIncome());
            userStats.put("expense", user.getExpense() == null ? 0L : user.getExpense());

            response.put("code", 200);
            response.put("response", "Dashboard loaded");
            response.put("userStats", userStats);
            response.put("transactions", transactions);

            return response;

        } catch (Exception e) {
            response.put("code", 500);
            response.put("response", "Invalid token or something went wrong");
            return response;
        }
    }

    public Object addTransaction(String token, Transaction transaction) {
        Map<String, Object> response = new HashMap<>();

        try {
            String jwt = token.replace("Bearer ", "");
            String email = jwtService.extractEmail(jwt);

            User user = userRepository.findByEmail(email);

            if (user == null) {
                response.put("code", 404);
                response.put("response", "User not found");
                return response;
            }

            Long oldIncome = user.getIncome() == null ? 0L : user.getIncome();
            Long oldExpense = user.getExpense() == null ? 0L : user.getExpense();
            Long oldBalance = user.getTotalBalance() == null ? 0L : user.getTotalBalance();

            Long amount = transaction.getAmount() == null ? 0L : transaction.getAmount();

            if (amount <= 0) {
                response.put("code", 400);
                response.put("response", "Amount should be greater than 0");
                return response;
            }

            String type = transaction.getType();

            if (type == null) {
                response.put("code", 400);
                response.put("response", "Transaction type is required");
                return response;
            }

            if (type.equalsIgnoreCase("income")) {
                user.setIncome(oldIncome + amount);
                user.setTotalBalance(oldBalance + amount);
                transaction.setType("income");
            } else if (type.equalsIgnoreCase("expense")) {
                user.setExpense(oldExpense + amount);
                user.setTotalBalance(oldBalance - amount);
                transaction.setType("expense");
            } else {
                response.put("code", 400);
                response.put("response", "Invalid transaction type");
                return response;
            }

            transaction.setEmail(email);
            transaction.setDate(LocalDateTime.now());

            userRepository.save(user);
            transactionRepository.save(transaction);

            List<Transaction> transactions =
                    transactionRepository.findByEmailOrderByDateDesc(email);

            Map<String, Object> userStats = new HashMap<>();
            userStats.put("totalBalance", user.getTotalBalance());
            userStats.put("income", user.getIncome());
            userStats.put("expense", user.getExpense());

            response.put("code", 200);
            response.put("response", "Transaction added successfully");
            response.put("userStats", userStats);
            response.put("transactions", transactions);

            return response;

        } catch (Exception e) {
            response.put("code", 500);
            response.put("response", "Invalid token or something went wrong");
            return response;
        }
    }

    public Object getAllTransactions(String token) {
        Map<String, Object> response = new HashMap<>();

        try {
            String jwt = token.replace("Bearer ", ""); // to get token
            String email = jwtService.extractEmail(jwt);

            User user = userRepository.findByEmail(email);

            if (user == null) {
                response.put("code", 404);
                response.put("response", "User not found");
                return response;
            }else{
                List<Transaction> transactions =
                        transactionRepository.findByEmailOrderByDateDesc(email);
                response.put("code",200);
                response.put("response",transactions);
            }

        }catch (Exception e){
            response.put("code",500);
            response.put("response","Error in Server");
        }
        return response;

    }
}