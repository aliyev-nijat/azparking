package az.nijat.azparking.repository;

import az.nijat.azparking.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryCarRepository extends JpaRepository<CarEntity, Long> {
}
