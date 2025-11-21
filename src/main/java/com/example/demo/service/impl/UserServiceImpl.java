package com.example.demo.service.impl;

import com.example.demo.dto.UserDto;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;

    private UserDto mapToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .role(user.getRole())
                .email(user.getEmail())
                .mobile(user.getMobile())
                .domain(user.getDomain())
                .password(user.getPassword())
                .ischanged(user.getIschanged())
                .build();
    }

    private User mapToEntity(UserDto dto) {
        return User.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .role(dto.getRole())
                .email(dto.getEmail())
                .mobile(dto.getMobile())
                .domain(dto.getDomain())
                .password(dto.getPassword())
                .ischanged(dto.getIschanged())
                .build();
    }

    @Override
    public UserDto create(UserDto dto) {
        User saved = repository.save(mapToEntity(dto));
        return mapToDto(saved);
    }

    @Override
    public UserDto getByUsername(String username) {
        User user = repository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDto(user);
    }
    
    @Override
    public UserDto getById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return mapToDto(user);
    }

    @Override
    public List<UserDto> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto update(Long id, UserDto dto) {
        User existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setUsername(dto.getUsername());
        existing.setRole(dto.getRole());
        existing.setEmail(dto.getEmail());
        existing.setMobile(dto.getMobile());
        existing.setDomain(dto.getDomain());
        existing.setPassword(dto.getPassword());
        existing.setIschanged(dto.getIschanged());

        User updated = repository.save(existing);
        return mapToDto(updated);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
    
    @Override
	public UserDto login(String username, String password) {
	    User user = repository.findByUsername(username)
	            .orElseThrow(() -> new RuntimeException("Invalid Username"));
	
	    if (!user.getPassword().equals(password)) {
	        throw new RuntimeException("Invalid password");
	    }
	
	    return mapToDto(user);
	}


}
	