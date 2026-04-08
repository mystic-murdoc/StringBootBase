package org.example.pp_3_1_1_springbootcrud.service;

import org.example.pp_3_1_1_springbootcrud.entity.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    List<User> getAllUsers();
    void saveUser(User user);
    void updateUser(User user);
    void deleteUser(Long id);
}
