package user_management.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import user_management.models.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}