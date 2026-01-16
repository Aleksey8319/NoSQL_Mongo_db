package ru.netology.NoSQL.repository;

import ru.netology.NoSQL.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import ru.netology.NoSQL.model.User;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
    User findByAge(int age);
}
