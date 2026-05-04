package com.sheila.usermanagement.dto;


import com.sheila.usermanagement.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserDTO {

    private String firstName;
    private String middleName;
    private String lastName;
    private String username;
    private String email;
    private String role;
    private UserStatus status;
}
