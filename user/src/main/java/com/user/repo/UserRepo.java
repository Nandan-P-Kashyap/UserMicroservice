package com.user.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.user.entities.UserEntity;
@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long> {
	boolean existsByUsername(String username);
    boolean existsByEmail(String email);

}
