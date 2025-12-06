package com.example.sistema.DTO;

public class RegisterDTO {

    private String cpf;
    private String senha;

    public RegisterDTO(){}

    public RegisterDTO(String cpf, String senha){
        this.cpf = cpf;
        this.senha = senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public String getSenha() {
        return senha;
    }
}
