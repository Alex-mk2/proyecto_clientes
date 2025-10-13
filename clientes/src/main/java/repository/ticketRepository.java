package repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import entity.ticketEntity;


@Repository
public interface ticketRepository extends JpaRepository<ticketEntity, Long> {

}
