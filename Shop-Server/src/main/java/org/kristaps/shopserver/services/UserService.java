package org.kristaps.shopserver.services;

import org.kristaps.shopserver.models.UserModel;
import org.kristaps.shopserver.repositories.UserRepository;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class UserService {

    private final UserRepository userRepository;

    public Long createUser(UserModel userModel) {
        UserModel user = userRepository.save(userModel);
        return user.getId();
    }

    public Long findByEmailAndPassword(String email, String password) {
        UserModel user = userRepository.findByEmailAndPassword(email, password);
        return user != null ? user.getId() : null;
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);

    }
}
