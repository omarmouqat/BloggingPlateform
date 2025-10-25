package com.app.userservice.Service;

import com.app.userservice.Dto.UserRequestDto;
import com.app.userservice.Dto.UserResponseDTO;
import com.app.userservice.Model.User;

import java.util.List;
import java.util.Optional;

public interface UserServiceInterface {

    List<Optional<UserResponseDTO>> getAllUsers();
    Optional<UserResponseDTO> getUserById(Long id);

    Optional<UserResponseDTO> addUser(UserRequestDto user);

    Optional<UserResponseDTO> updateUser(UserRequestDto userRequest);
    Optional<UserResponseDTO> deleteUser(Long id);
}
