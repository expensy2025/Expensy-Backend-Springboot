package expensy.backendProgram.services;

import expensy.backendProgram.models.User;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    public Object registerUser(User user);
    public Object loginUser(String email,String password);
    public Object getUser(String token);
}
