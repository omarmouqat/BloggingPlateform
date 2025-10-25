package com.app.userservice.Dto;

import com.app.userservice.Model.Gender;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserRequestDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String username;
    private Gender gender;
    private String email;
    private String phone;
    private String address;
}
