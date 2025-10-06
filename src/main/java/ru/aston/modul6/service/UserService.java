package ru.aston.modul6.service;

import ru.aston.modul6.dto.UserCreateDto;
import ru.aston.modul6.dto.UserDto;
import ru.aston.modul6.dto.UserUpdateDto;

import java.util.List;

public interface UserService {
    UserDto createUser(UserCreateDto userCreateDto);

    UserDto getUserById(Long id);

    List<UserDto> getAllUsers();

    UserDto updateUser(Long id, UserUpdateDto userUpdateDto);

    void deleteUser(Long id);
}
