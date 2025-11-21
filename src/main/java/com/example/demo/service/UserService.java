package com.example.demo.service;

import com.example.demo.dto.UserDto;
import java.util.List;


public interface UserService {
    UserDto create(UserDto dto);
    UserDto getById(Long id);
    UserDto getByUsername(String username);
    List<UserDto> getAll();
    UserDto update(Long id, UserDto dto);
    void delete(Long id);
    
    UserDto login(String username, String password);

}
