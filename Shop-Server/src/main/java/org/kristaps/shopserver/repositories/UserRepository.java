package org.kristaps.shopserver.repositories;

import org.kristaps.shopserver.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface UserRepository extends JpaRepository<UserModel, Long> {

    boolean existsByEmail(String email);

    UserModel findByEmailAndPassword(String email, String password);

}
