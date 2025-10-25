package com.app.userservice.Mapper;

import com.app.userservice.Dto.UserRequestDto;
import com.app.userservice.Dto.UserResponseDTO;
import com.app.userservice.Model.User;

import java.util.Optional;

public interface MapperInterface {
    public UserResponseDTO UserToUserResponseDTO(User user);
    public User UserRequestDTOToUser(UserRequestDto userResponseDTO);
}
