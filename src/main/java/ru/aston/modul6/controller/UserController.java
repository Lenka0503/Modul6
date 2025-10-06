package ru.aston.modul6.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.aston.modul6.dto.UserCreateDto;
import ru.aston.modul6.dto.UserDto;
import ru.aston.modul6.dto.UserUpdateDto;
import ru.aston.modul6.service.UserService;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Пользователи", description = "API для управления пользователями (CRUD + HATEOAS)")
public class UserController {

    private final UserService userService;

    @Operation(summary = "Получить список всех пользователей",
            description = "Возвращает список всех пользователей в системе с HATEOAS-ссылками")
    @GetMapping
    public List<EntityModel<UserDto>> getAllUsers() {
        return userService.getAllUsers().stream()
                .map(dto -> EntityModel.of(dto,
                        linkTo(methodOn(UserController.class).getUserById(dto.id())).withSelfRel(),
                        linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users")))
                .collect(Collectors.toList());
    }

    @Operation(summary = "Получить пользователя по ID",
            description = "Возвращает пользователя с указанным идентификатором и HATEOAS-ссылками")
    @GetMapping("/{id}")
    public EntityModel<UserDto> getUserById(@PathVariable Long id) {
        UserDto dto = userService.getUserById(id);
        return EntityModel.of(dto,
                linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel(),
                linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
    }

    @Operation(summary = "Создать нового пользователя",
            description = "Создаёт нового пользователя и возвращает его данные с HATEOAS-ссылками")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EntityModel<UserDto> createUser(@RequestBody UserCreateDto createDto) {
        UserDto dto = userService.createUser(createDto);
        return EntityModel.of(dto,
                linkTo(methodOn(UserController.class).getUserById(dto.id())).withSelfRel(),
                linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
    }

    @Operation(summary = "Обновить пользователя",
            description = "Обновляет данные пользователя по ID и возвращает обновлённую информацию с HATEOAS-ссылками")
    @PutMapping("/{id}")
    public EntityModel<UserDto> updateUser(@PathVariable Long id, @RequestBody UserUpdateDto updateDto) {
        UserDto dto = userService.updateUser(id, updateDto);
        return EntityModel.of(dto,
                linkTo(methodOn(UserController.class).getUserById(dto.id())).withSelfRel(),
                linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
    }

    @Operation(summary = "Удалить пользователя",
            description = "Удаляет пользователя по ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
