package com.votingproject.votingprojectaastha.register;



import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RegisterService {

    @Autowired
    private RegisterRepository repository;

    public String saveUser(Register user) {
        Optional<Register> existingUser = repository.findByEmail(user.getEmail());
        if (existingUser.isPresent()) {
            return "Email already registered!";
        }
        repository.save(user);
        return "Registration successful! Please login.";
    }

    public Register authenticate(String email, String password) {
        Optional<Register> user = repository.findByEmail(email);
        return user.filter(u -> u.getPassword().equals(password)).orElse(null);
    }

    public Register getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void updateUser(Register user) {
        repository.save(user);
    }
}
