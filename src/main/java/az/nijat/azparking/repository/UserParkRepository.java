package az.nijat.azparking.repository;

import az.nijat.azparking.entity.UserParkEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserParkRepository extends JpaRepository<UserParkEntity, Long> {
}
