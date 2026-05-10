package com.example.pc1_practica.controller;

import com.example.pc1_practica.dto.*;
import com.example.pc1_practica.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/users/register")
    public ResponseEntity<ResponseUserDto> register(@Valid @RequestBody RequestUserDto dto) {
        ResponseUserDto response = userService.register(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        var user = userService.findById(id);
        return ResponseEntity.ok(new ResponseUserDto(user.getId()));
    }
}
