package com.siddhi.cineverse.repository;

import com.siddhi.cineverse.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public class UserRepository {
    public interface UserRepository extends JpaRepository<User,Long>{

    }
}
