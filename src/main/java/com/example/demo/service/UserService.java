// AI-assisted
package com.example.demo.service;

import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class UserService {
    private final UserMapper mapper;

    public UserService(UserMapper mapper) { this.mapper = mapper; }

    public List<User> findAll() { return mapper.findAll(); }

    public User findById(Long id) {
        User user = mapper.findById(id);
        if (user == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        return user;
    }

    public User create(User user) {
        user.setId(null);
        mapper.insert(user);
        return user;
    }

    public User update(Long id, User user) {
        findById(id);
        user.setId(id);
        mapper.update(user);
        return user;
    }

    public void delete(Long id) {
        if (mapper.delete(id) == 0) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
    }
}
