// AI-assisted
package com.example.demo.entity;

import jakarta.validation.constraints.*;

public class User {
    private Long id;
    @NotBlank @Size(max = 50)
    private String username;
    @NotBlank @Email @Size(max = 100)
    private String email;
    @Min(0) @Max(150)
    private Integer age;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}
