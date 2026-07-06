package expensy.backendProgram.repository;

import expensy.backendProgram.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);

    @Query("SELECT U FROM User U WHERE U.email = :email")
    public User findByEmail(@Param("email") String email);


}
