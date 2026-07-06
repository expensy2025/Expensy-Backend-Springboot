package expensy.backendProgram.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    String name;
    String email;
     Long totalBalance;
     Long income;
     Long expense;
}
