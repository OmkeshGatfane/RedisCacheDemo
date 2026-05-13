package com.omkesh.user.controller;

import com.omkesh.user.entity.Users;
import com.omkesh.user.dto.UserDTO;
import com.omkesh.user.service.CacheValidation;
import com.omkesh.user.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UsersController {

    private final UserService userService;
    private final CacheValidation cacheValidation;
    public UsersController(UserService userService, CacheValidation cacheValidation) {
        this.userService = userService;
        this.cacheValidation = cacheValidation;
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getAllUsers(){
        List<UserDTO> usersList = userService.getAllUsers();
        return Optional.ofNullable(usersList)
                .filter(list -> !list.isEmpty())
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.noContent().build());
    }

    @PostMapping("/save")
    public ResponseEntity<UserDTO>  saveUser(@RequestBody UserDTO user){
       return Optional.of(userService.saveUser(user)).filter(Objects::nonNull).map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());

    }

    @PutMapping("/update")
    public ResponseEntity<UserDTO> updateUserRole(@RequestBody UserDTO user){
        Users oldUser = userService.findByName(user.getName());
        userService.updateUserRole(oldUser,user.getRole());
        return Optional.ofNullable(user)
                .filter(Objects::nonNull)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Integer id){
        UserDTO userById = userService.getUserById(id);
        System.out.println(userById);
        return Optional.ofNullable(userById)
                .filter(Objects::nonNull)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.noContent().build());
    }

    @GetMapping("/cache")
    public void printCache(){
    cacheValidation.printCache("user");
    }
}
