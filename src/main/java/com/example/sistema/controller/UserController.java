package com.example.sistema.controller;

import com.example.sistema.DTO.LoginDTO;
import com.example.sistema.DTO.RegisterDTO;
import com.example.sistema.model.Users;
import com.example.sistema.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/usuarios")
public class UserController {

    private final UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<Users> findAll() {
        return userService.findAll();
    }

    @GetMapping("/cpf/{cpf}")
    public boolean existsByCpf(@PathVariable String cpf){
        return userService.existsByCpf(cpf);
    }

    @PutMapping("/senha/cpf")
    public Map<String, Integer> atualizarPassword(
            @RequestBody RegisterDTO registerDTO){

        int result = userService.updatePassword(registerDTO.getSenha(), registerDTO.getCpf());

       return Map.of("status", result);
    }

    @GetMapping("/name/{cpf}")
    public Map<String, String> getNameByCpf(@PathVariable String cpf){
        return userService.getNameByCpf(cpf);
    }

    @PostMapping("/login")
    public Map<String, Boolean> isValidLogin(@RequestBody LoginDTO loginDTO){
        return userService.isValidLogin(loginDTO.getCpf(), loginDTO.getSenha());
    }

    @GetMapping("/cpf/isRegister/{cpf}")
    public Map<String, Boolean> isUserRegistered(@PathVariable String cpf){
        return userService.isUserRegistered(cpf);
    }



}
