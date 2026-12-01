package dev.folomkin.users.service;

import dev.folomkin.users.entity.User;
import dev.folomkin.users.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public Optional<User> getUserById(String id) {
        return repository.findById(id);
    }

    public User createUser(User user) {
        log.info("СОЗДАНИЕ ПОЛЬЗОВАТЕЛЯ!");
        return repository.save(user);
    }
}
