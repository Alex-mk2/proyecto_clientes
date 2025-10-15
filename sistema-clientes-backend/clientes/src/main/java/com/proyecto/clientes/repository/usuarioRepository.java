package com.proyecto.clientes.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.proyecto.clientes.entity.usuarioEntity;
import java.util.Optional;


@Repository
public interface usuarioRepository extends JpaRepository<usuarioEntity, Long>{


    Optional<usuarioEntity> findByUsername(String username);
}
