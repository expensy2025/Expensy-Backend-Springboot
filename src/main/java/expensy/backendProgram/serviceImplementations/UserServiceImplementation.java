package expensy.backendProgram.serviceImplementations;

import expensy.backendProgram.models.User;
import expensy.backendProgram.repository.UserRepository;
import expensy.backendProgram.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    JwtService jwtService;

    @Override
    public Object registerUser(User user) {
        Map<String, Object> response = new HashMap<>();

        try {
            if (userRepository.existsByEmail(user.getEmail())) {
                response.put("code", 400);
                response.put("response", "Email already exists");
                return response;
            }

            if (user.getTotalBalance() == null) user.setTotalBalance(0L);
            if (user.getIncome() == null) user.setIncome(0L);
            if (user.getExpense() == null) user.setExpense(0L);

            userRepository.save(user);

            response.put("code", 200);
            response.put("response", "User registered successfully");
            return response;

        } catch (Exception e) {
            e.printStackTrace();
            response.put("code", 500);
            response.put("response", e.getMessage());
            return response;
        }
    }

    @Override
    public Object loginUser(String email, String password) {
        Map<String, Object> response = new HashMap<>();

        try {
            User user = userRepository.findByEmail(email.trim());

            if (user == null) {
                response.put("code", 404);
                response.put("response", "Email does not exist");
                return response;
            }

            if (!user.getPassword().equals(password)) {
                response.put("code", 401);
                response.put("response", "Wrong password");
                return response;
            }

            String token = jwtService.generateJWT(user.getEmail()).toString();

            response.put("code", 200);
            response.put("response", token);
            return response;

        } catch (Exception e) {
            e.printStackTrace();
            response.put("code", 500);
            response.put("response", e.getMessage());
            return response;
        }
    }

    @Override
    public Object getUser(String token) {
        Map<String,Object>response =  new HashMap<>();
        try{
            String email = jwtService.extractEmail(token);
            User user = userRepository.findByEmail(email.trim());

            if(user == null){
                response.put("code",300);
                response.put("response","User Not Found !!");
                response.put("user",user);
                return response;
            }

            response.put("code",200);
            response.put("response","User found");
            response.put("user",user);


        }catch(Exception e){
            response.put("code",500);
            response.put("response","Server Error");
            response.put("user",null);
        }
        return response;
    }
}