package com.example.sistema.service;

import com.example.sistema.model.Users;
import com.example.sistema.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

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
    public int updatePassword(String newPassword, String cpf){
        return userRepository.updatePassword( newPassword, cpf);
    }

    public Map<String, String> getNameByCpf(String cpf){
        return Map.of("name", userRepository.getNameByCpf(cpf));
    }

    public Map<String, Boolean> isValidLogin(String cpf, String senha){
        return Map.of( "exists", userRepository.isValidLogin(cpf, senha));
    }

    public Map<String, Boolean> isUserRegistered(String cpf){
        return Map.of("null", userRepository.isUserRegistered(cpf));
    }



}
