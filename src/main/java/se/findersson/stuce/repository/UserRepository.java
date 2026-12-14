package se.findersson.stuce.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.findersson.stuce.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}