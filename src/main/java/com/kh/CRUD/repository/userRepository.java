package com.kh.CRUD.repository;

import com.kh.CRUD.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface userRepository extends JpaRepository<User, Long>{
    List<User> findByName (String name);
}
