package com.sheila.usermanagement.controller;

import com.sheila.usermanagement.dto.UpdateUserDTO;
import com.sheila.usermanagement.dto.UserDTO;
import com.sheila.usermanagement.enums.UserStatus;
import com.sheila.usermanagement.model.Users;
import com.sheila.usermanagement.service.UserService;
import com.sheila.usermanagement.utils.enums.ResponseType;
import com.sheila.usermanagement.utils.responses.CustomResponse;
import jakarta.validation.Valid;
import lombok.Builder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@Builder
@RestController
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")

    public CustomResponse getAllUsers(){
        List<UserDTO> users = userService.getAllUsers();

        System.out.println("Controller users: " + users);
        return CustomResponse.builder()
                .payLoad(users)
                .build();
    }

    @PostMapping("/new-user")
    public CustomResponse createUser(@Valid @RequestBody UserDTO userDTO) {
        UserDTO createdUser = userService.addNewUser(userDTO);

        return CustomResponse.builder()
                .payLoad(createdUser)
                .responseType(ResponseType.SUCCESS)
                .message("User added successfully")
                .build();
    }

    @PatchMapping("/update-user/{id}")
    public CustomResponse updateUser(@PathVariable Long id, @RequestBody UpdateUserDTO updateUserDTO) {
        UpdateUserDTO user = userService.updateUser(id, updateUserDTO);

        return CustomResponse.builder()
                .payLoad(user)
                .responseType(ResponseType.SUCCESS)
                .message("User updated successfully")
                .build();
    }

    @DeleteMapping("/delete-user/{id}")
    public CustomResponse deleteUser(@PathVariable Long id){

        userService.deleteUserById(id);

        return CustomResponse.builder()
                .responseType(ResponseType.SUCCESS)
                .message("User deleted sucessfully")
                .build();
    }

    @GetMapping("/users/search")

    public CustomResponse searchUserByParam(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String middleName,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) UserStatus status){

        List<UserDTO> users = userService.searchUsersByParams(firstName,lastName,middleName,username,email,role,status);

        System.out.println("Controller users: " + users);
        return CustomResponse.builder()
                .payLoad(users)
                .build();

    }


}
