package az.nijat.azparking.repository;

import az.nijat.azparking.entity.UserParkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserParkRepository extends JpaRepository<UserParkEntity, Long> {
}
