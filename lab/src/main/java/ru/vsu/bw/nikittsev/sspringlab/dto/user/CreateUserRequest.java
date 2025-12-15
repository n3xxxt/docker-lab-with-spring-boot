package ru.vsu.bw.nikittsev.sspringlab.dto.user;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateUserRequest {
    @NotBlank
    @Size(min = 6, message = "Логин должен быть длиннее 6 символов")
    String username;
    @NotBlank
    @Size(min = 6, message = "Пароль должен быть длиннее 6 символов")
    String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
