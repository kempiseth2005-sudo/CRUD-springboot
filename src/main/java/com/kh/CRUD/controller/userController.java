package com.kh.CRUD.controller;
import com.kh.CRUD.model.User;
import com.kh.CRUD.service.userService;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@RestController
@RequestMapping("/users")

public class userController {

    private final userService userService;

    public userController(userService userService) {
        this.userService = userService;
    }

    @GetMapping(params = "!name")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @GetMapping(params = "name")
    public List<User> search(@RequestParam String name) {
        return userService.search(name);
    }

    @PostMapping
    public User create(@Valid @RequestBody User user) {
        return userService.create(user);
    }

    @GetMapping("{id}")
    public User find(@PathVariable Long id) {
        return userService.find(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PutMapping("{id}")
    public User update(@PathVariable Long id, @RequestBody User updateDetail) {
        return userService.Update(id, updateDetail)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("{id}")
    public void delete(@PathVariable Long id) {
        if (!userService.delete(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

}
