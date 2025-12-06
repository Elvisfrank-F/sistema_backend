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
    int updatePassword(@Param("senha") String senha, @Param("cpf") String cpf);

    @Query (
            value = "SELECT nome FROM autorizados WHERE cpf = :cpf",
            nativeQuery = true
    )
    String getNameByCpf(@Param("cpf") String cpf);

    @Query(
            value = "SELECT EXISTS(SELECT 1 FROM autorizados WHERE cpf = :cpf AND senha = :senha)",
            nativeQuery = true
    )
    boolean isValidLogin(@Param("cpf") String cpf, @Param("senha") String senha);

    @Query(

            value = "SELECT EXISTS(SELECT 1 FROM autorizados WHERE cpf = :cpf AND senha IS NULL)",
            nativeQuery = true
    )
    boolean isUserRegistered(@Param("cpf") String cpf);


}
