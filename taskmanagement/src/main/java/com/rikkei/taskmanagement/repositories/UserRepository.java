package com.rikkei.taskmanagement.repositories;

import com.rikkei.taskmanagement.enums.Role;
import com.rikkei.taskmanagement.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>(
            List.of(
                    new User(1L, "KIM TỎA", "kt@gmail.com", Role.ADMIN),
                    new User(2L, "BÉ SÂU", "bs@gmail.com", Role.ADMIN),
                    new User(3L, "QUỐC TỊNH", "qt@gmail.com", Role.USER)
            )
    );

    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    public Optional<User> findById(Long id) {
        return users.stream().filter(user -> Objects.equals(user.getId(), id)).findFirst();
    }

}
