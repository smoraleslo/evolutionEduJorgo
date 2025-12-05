package com.evoedu.backend.User;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByVerificationCode(String verificationCode);

    
    @Query("SELECT u FROM User u WHERE CONCAT(u.username, u.email) LIKE %?1%")
	public List<User> findAll(String key);
}
