package ru.vsu.bw.nikittsev.sspringlab.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.vsu.bw.nikittsev.sspringlab.dto.user.CreateUserRequest;
import ru.vsu.bw.nikittsev.sspringlab.dto.user.CreateUserResponse;
import ru.vsu.bw.nikittsev.sspringlab.exceptions.ExcitingException;
import ru.vsu.bw.nikittsev.sspringlab.exceptions.NotFoundException;
import ru.vsu.bw.nikittsev.sspringlab.models.User;
import ru.vsu.bw.nikittsev.sspringlab.repositories.UserRepository;
import ru.vsu.bw.nikittsev.sspringlab.utils.PasswordHasher;

import java.util.Optional;

@Service
public class UserService {

    final private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> findByLogin(String username) {
        return userRepository.findByUsername(username);
    }

    public CreateUserResponse createUser(CreateUserRequest userRequest) {
        Optional<User> existing = userRepository.findByUsername(userRequest.getUsername());

        if (existing.isPresent()) {
            throw new ExcitingException("Такой пользователь уже существует");
        }

        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setPasswordHash(PasswordHasher.hashPassword(userRequest.getPassword()));
        userRepository.save(user);
        Optional<User> savedUser = userRepository.findByUsername(user.getUsername());

        return new CreateUserResponse(savedUser.get().getUsername(), savedUser.get().getId());
    }
}
