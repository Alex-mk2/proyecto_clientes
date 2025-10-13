package repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import entity.usuarioEntity;


@Repository
public interface usuarioRepository extends JpaRepository<usuarioEntity, Long>{

}
