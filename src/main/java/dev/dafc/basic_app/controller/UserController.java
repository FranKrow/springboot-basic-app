package dev.dafc.basic_app.controller;

import org.springframework.web.bind.annotation.RestController;

import dev.dafc.basic_app.dto.UserDTO;
import dev.dafc.basic_app.service.UserService;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping()
    public List<UserDTO> getAll() {
        return userService.getAll();
    }

    @PostMapping()
    public UserDTO create(@RequestBody UserDTO userDTO) {
        return userService.create(userDTO);
    }

}
