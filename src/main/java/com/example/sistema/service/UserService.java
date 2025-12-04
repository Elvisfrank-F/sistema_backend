package com.example.sistema.service;

import com.example.sistema.model.Users;
import com.example.sistema.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<Users> findAll(){

        return userRepository.findAll();

    }

    public boolean existsByCpf(String cpf) {
        return userRepository.existsByCpf(cpf);
    }

    @Transactional
    public void updatePassword(String newPassword, String cpf){
        userRepository.updatePassword( newPassword, cpf);
    }



}
