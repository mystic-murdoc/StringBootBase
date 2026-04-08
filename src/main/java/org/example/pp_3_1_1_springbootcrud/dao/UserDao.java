package org.example.pp_3_1_1_springbootcrud.dao;

import org.example.pp_3_1_1_springbootcrud.entity.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserDao {

    List<User> getAllUsers();
    void saveUser(User user);
    void updateUser(User user);
    void deleteUser(Long id);
}
