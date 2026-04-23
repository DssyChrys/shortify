package com.shortify.demo.controller;

import com.shortify.demo.dto.UserCreateDto;
import com.shortify.demo.model.User;
import com.shortify.demo.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/create")
    public User create(@RequestBody UserCreateDto dto){
        return userService.create(dto);
    }

    @GetMapping("/index")
    public List<User> index(){
        return userService.index();
    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable UUID id, @RequestBody UserCreateDto dto){
        return userService.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable UUID id){
        return userService.delete(id);
    }
}