package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

	private Long id;
    private String username;
    private String role;
    private String email;
    private String mobile;
    private String domain;
    private String password;
    private Boolean ischanged;
}