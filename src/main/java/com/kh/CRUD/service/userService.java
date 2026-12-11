package com.kh.CRUD.service;

import com.kh.CRUD.model.User;
import com.kh.CRUD.repository.userRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class userService {
    private final userRepository userRepository;

    public userService(userRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public User create(User user) {
        user.setId(null);
        return userRepository.save(user);
    }

    public Optional<User> find(Long id) {
        return userRepository.findById(id);
    }

    public boolean delete(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }

    public List<User> search (String name) {
        return userRepository.findByName(name);
    }

    public Optional<User> Update (Long id, User updateDetail){
        return userRepository.findById(id)
                .map(existing -> {
                    existing.setName(updateDetail.getName());
                    existing.setAge(updateDetail.getAge());
                    return userRepository.save(existing);
                });
    }

    public List<User> createUsers(List<User> users) {
        return userRepository.saveAll(users);
    }

}
