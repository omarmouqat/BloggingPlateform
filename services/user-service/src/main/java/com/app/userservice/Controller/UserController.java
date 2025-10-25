package com.app.userservice.Controller;


import com.app.userservice.Dto.UserRequestDto;
import com.app.userservice.Dto.UserResponseDTO;
import com.app.userservice.Mapper.MapperImplement;
import com.app.userservice.Mapper.MapperInterface;
import com.app.userservice.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final MapperInterface mapper;
    @GetMapping
    public List<Optional<UserResponseDTO>> getAllUsers() {
        return userService.getAllUsers();
    }
    @GetMapping("/{id}")
    public Optional<UserResponseDTO> findById(@PathVariable Long id) {
        return userService.getUserById(id);
    }
    @PostMapping
    public Optional<UserResponseDTO> addUser(@RequestBody UserRequestDto body){
        return userService.addUser(body);
    }
    @PutMapping
    public Optional<UserResponseDTO> updateUser(@RequestBody UserRequestDto body){
        return userService.updateUser(body);
    }
    @DeleteMapping("/{id}")
    public Optional<UserResponseDTO> deleteUser(@PathVariable Long id){
        return userService.deleteUser(id);
    }
}
