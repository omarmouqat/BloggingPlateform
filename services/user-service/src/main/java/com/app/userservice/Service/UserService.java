package com.app.userservice.Service;

import com.app.userservice.Dto.UserRequestDto;
import com.app.userservice.Dto.UserResponseDTO;
import com.app.userservice.Exceptions.InvalidUserException;
import com.app.userservice.Exceptions.UserNotFoundException;
import com.app.userservice.Mapper.MapperInterface;
import com.app.userservice.Model.User;
import com.app.userservice.Repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Component
public class UserService implements UserServiceInterface{
    private final UserRepository userRepository;
    private final MapperInterface mapper;

    @Override
    public List<Optional<UserResponseDTO>> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<Optional<UserResponseDTO>> userResponseDTOs = new ArrayList<>();
        users.forEach(user -> {
            userResponseDTOs.add(Optional.of(mapper.UserToUserResponseDTO(user)));
        });
        return userResponseDTOs;
    }

    @Override
    public Optional<UserResponseDTO> getUserById(Long id) {
        User user = userRepository.findById(id).orElse(null);
        if (user == null) {
            throw new UserNotFoundException("the user with id of : " + id + " was not found!");
        }
        return Optional.of(mapper.UserToUserResponseDTO(user));
    }

    @Override
    public Optional<UserResponseDTO> addUser(UserRequestDto user) {
        if (userRepository.existsByEmail(user.getEmail()) || userRepository.existsByUsername(user.getUsername())) {
            throw new InvalidUserException("User with this email or username already exists!");
        }
        User useradded = userRepository.save(mapper.UserRequestDTOToUser(user));

        return Optional.of(mapper.UserToUserResponseDTO(useradded));
    }

    @Override
    @Transactional
    public Optional<UserResponseDTO> updateUser(UserRequestDto userRequest) {

        User existingUser = userRepository.findById(userRequest.getId())
                .orElseThrow(() -> new UserNotFoundException(
                        "User with id " + userRequest.getId() + " not found!"
                ));


        User userWithSameEmail = userRepository.findUserByEmail(userRequest.getEmail());
        if (userWithSameEmail != null && !userWithSameEmail.getId().equals(existingUser.getId())) {
            throw new InvalidUserException("Email '" + userRequest.getEmail() + "' is already taken!");
        }


        User userWithSameUsername = userRepository.findUserByUsername(userRequest.getUsername());
        if (userWithSameUsername != null && !userWithSameUsername.getId().equals(existingUser.getId())) {
            throw new InvalidUserException("Username '" + userRequest.getUsername() + "' is already taken!");
        }


        existingUser.setFirstName(userRequest.getFirstName());
        existingUser.setLastName(userRequest.getLastName());
        existingUser.setUsername(userRequest.getUsername());
        existingUser.setEmail(userRequest.getEmail());
        existingUser.setAddress(userRequest.getAddress());
        existingUser.setPhone(userRequest.getPhone());
        existingUser.setGender(userRequest.getGender());

        
        User savedUser = userRepository.save(existingUser);

        return Optional.of(mapper.UserToUserResponseDTO(savedUser));
    }



    @Override
    public Optional<UserResponseDTO> deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("the user with id of : " + id + " was not found!"));
        userRepository.delete(user);
        return Optional.of(mapper.UserToUserResponseDTO(user));
    }
}
