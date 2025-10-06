package ru.aston.modul6.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.aston.modul6.dto.UserCreateDto;
import ru.aston.modul6.dto.UserDto;
import ru.aston.modul6.dto.UserUpdateDto;
import ru.aston.modul6.entity.User;
import ru.aston.modul6.mapper.UserMapper;
import ru.aston.modul6.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository repository;
    private final UserMapper mapper;

    @Override
    @Transactional
    public UserDto createUser(UserCreateDto dto) {
        if (repository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("Email уже существует");
        }
        User user = mapper.toEntity(dto);
        User savedUser = repository.save(user);
        return mapper.toDto(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getUserById(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь не найден"));
        return mapper.toDto(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserDto> getAllUsers() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserDto updateUser(Long id, UserUpdateDto dto) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь не найден"));
        mapper.updateEntity(dto, user);
        User updated = repository.save(user);
        return mapper.toDto(updated);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        User user = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Пользователь не найден"));
        repository.deleteById(id);
    }
}
