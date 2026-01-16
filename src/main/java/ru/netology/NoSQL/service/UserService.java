package ru.netology.NoSQL.service;

import ru.netology.NoSQL.model.User;
import ru.netology.NoSQL.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found user with id - %s".formatted(id)));
    }

    public User getByName(String name) {
        return userRepository.findById(name)
                .orElseThrow(() -> new RuntimeException("Not found user with name - %s".formatted(name)));
    }

    public User getByAge(int age) {
        return userRepository.findByAge(age);

    }

    public User create(User user) {
        return userRepository.save(user);
    }

    public User update(String id, User user) {
        user.setId(id);
        return userRepository.save(user);
    }

    public void delete(String id) {
        userRepository.deleteById(id);
    }
}
