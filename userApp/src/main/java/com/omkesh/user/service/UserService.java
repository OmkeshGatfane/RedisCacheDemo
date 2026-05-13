package com.omkesh.user.service;

import com.omkesh.user.dto.UserDTO;
import com.omkesh.user.entity.Users;
import com.omkesh.user.mapper.UserMapper;
import com.omkesh.user.repository.UserRepository;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Cacheable(value = "user",key = "#id")
    public UserDTO getUserById(Integer id){
        Users users = userRepository.findById(id).orElse(null);
        System.out.println(users);
        return userMapper.toDto(users);
    }

    public List<UserDTO> getAllUsers(){
        return userRepository.findAll().stream().map(user -> userMapper.toDto(user)).toList();
    }

    public UserDTO saveUser(UserDTO user) {
        return userMapper.toDto(userRepository.save(userMapper.toEntity(user)));
    }

    public Users findByName(String name){
        Users user = userRepository.findByName(name);
        System.out.println(user);
        return user;
    }

    @CachePut(value = "user",key = "#users.userId")
    public UserDTO updateUserRole(Users users,String role) {
        users.setRole(role);
        return userMapper.toDto(userRepository.save(users));
    }
}
