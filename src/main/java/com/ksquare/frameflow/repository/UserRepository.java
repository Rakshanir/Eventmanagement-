package com.ksquare.frameflow.repository;
import com.ksquare.frameflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User>
    findByUserNameAndPassword(
            String userName,
            String password);
}