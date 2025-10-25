package com.app.userservice.Mapper;

import com.app.userservice.Dto.UserRequestDto;
import com.app.userservice.Dto.UserResponseDTO;
import com.app.userservice.Exceptions.UserNotFoundException;
import com.app.userservice.Model.User;
import com.app.userservice.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@RequiredArgsConstructor
@Component
public class MapperImplement implements MapperInterface{

    private final UserResponseDTO userResponseDTO = new UserResponseDTO();
    private final UserRepository userRepository;
    @Override
    public UserResponseDTO UserToUserResponseDTO(User user) {
        return
                UserResponseDTO.builder()
                        .id(user.getId())
                        .firstName(user.getFirstName())
                        .lastName(user.getLastName())
                        .username(user.getUsername())
                        .gender(user.getGender())
                        .email(user.getEmail())
                        .address(user.getAddress())
                        .phone(user.getPhone())
                        .build();
    }

    @Override
    public User UserRequestDTOToUser(UserRequestDto userrequestdto) {
        return User.builder()
                .id(userrequestdto.getId())
                .firstName(userrequestdto.getFirstName())
                .lastName(userrequestdto.getLastName())
                .username(userrequestdto.getUsername())
                .email(userrequestdto.getEmail())
                .address(userrequestdto.getAddress())
                .phone(userrequestdto.getPhone())
                .gender(userrequestdto.getGender())
                .build();
    }
}
