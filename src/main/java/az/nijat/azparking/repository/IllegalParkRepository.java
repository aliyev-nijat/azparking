package az.nijat.azparking.repository;

import az.nijat.azparking.entity.IllegalParkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IllegalParkRepository extends JpaRepository<IllegalParkEntity, Long> {
}
