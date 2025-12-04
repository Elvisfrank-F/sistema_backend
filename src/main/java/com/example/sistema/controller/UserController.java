package com.example.sistema.controller;

import com.example.sistema.model.Users;
import com.example.sistema.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping("/senha/cpf/{cpf}")
    public void atualizarPassword(
            @PathVariable String cpf,
            @RequestBody String senha){
        userService.updatePassword(senha, cpf);
    }





}
