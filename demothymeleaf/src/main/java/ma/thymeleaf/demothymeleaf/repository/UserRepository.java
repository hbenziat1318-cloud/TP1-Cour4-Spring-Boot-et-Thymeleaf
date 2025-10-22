package ma.thymeleaf.demothymeleaf.repository;

import ma.thymeleaf.demothymeleaf.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
    // Les méthodes CRUD sont fournies automatiquement par Spring Data
}