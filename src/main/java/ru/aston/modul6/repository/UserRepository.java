package ru.aston.modul6.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.aston.modul6.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
