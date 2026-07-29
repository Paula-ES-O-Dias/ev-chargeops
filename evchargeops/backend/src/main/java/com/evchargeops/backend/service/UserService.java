package com.evchargeops.backend.service;

import com.evchargeops.backend.exception.BadRequestException;
import com.evchargeops.backend.exception.DuplicateResourceException;
import com.evchargeops.backend.exception.ResourceNotFoundException;
import com.evchargeops.backend.model.User;
import com.evchargeops.backend.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public User create(User user) {
        validateUser(user);

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateResourceException(
                    "Já existe um usuário com esse e-mail."
            );
        }

        user.setActive(true);

        return userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Usuário não encontrado."
                        )
                );
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional
    public User deactivate(Long id) {
        User user = findById(id);
        user.setActive(false);

        return userRepository.save(user);
    }

    private void validateUser(User user) {
        if (user == null) {
            throw new BadRequestException(
                    "Os dados do usuário são obrigatórios."
            );
        }

        if (user.getName() == null || user.getName().isBlank()) {
            throw new BadRequestException(
                    "O nome do usuário é obrigatório."
            );
        }

        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new BadRequestException(
                    "O e-mail do usuário é obrigatório."
            );
        }

        if (user.getPassword() == null || user.getPassword().length() < 8) {
            throw new BadRequestException(
                    "A senha deve possuir pelo menos 8 caracteres."
            );
        }

        if (user.getRole() == null) {
            throw new BadRequestException(
                    "O perfil do usuário é obrigatório."
            );
        }
    }
}