package repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import entity.clienteEntity;

@Repository
public interface clienteRepository extends JpaRepository<clienteEntity, Long>{

}
