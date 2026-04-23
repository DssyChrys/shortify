package com.shortify.demo.service;

import com.shortify.demo.dto.UserCreateDto;   // ← Ajoute cet import
import com.shortify.demo.model.User;
import java.util.List;
import java.util.UUID;

public interface UserService {

    User create(UserCreateDto dto);

    List<User> index();

    User update(UUID id, UserCreateDto dto);

    String delete(UUID id);
}