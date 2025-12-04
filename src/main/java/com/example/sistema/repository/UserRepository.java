package com.example.sistema.repository;

import com.example.sistema.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<Users, Long> {

    boolean existsByCpf(String cpf);

    @Modifying
    @Query(
            value = "UPDATE autorizados SET senha = :senha WHERE cpf = :cpf",
              nativeQuery = true
    )
    void updatePassword(@Param("senha") String senha, @Param("cpf") String cpf);

}
