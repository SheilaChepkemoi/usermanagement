package com.sheila.usermanagement.service;
import com.sheila.usermanagement.dto.UpdateUserDTO;
import com.sheila.usermanagement.dto.UserDTO;
import com.sheila.usermanagement.enums.UserStatus;
import com.sheila.usermanagement.model.Users;
import com.sheila.usermanagement.repo.UserRepo;
import com.sheila.usermanagement.utils.enums.ErrorCode;
import com.sheila.usermanagement.utils.exceptions.ApiException;
import com.sheila.usermanagement.utils.exceptions.ResourceNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepo userRepo;
    private final ModelMapper modelMapper = new ModelMapper();

    public UserService(UserRepo userrepo) {
        this.userRepo = userrepo;
    }

    public List<UserDTO> getAllUsers(){

        List<Users> users = userRepo.findAllByDeletedFalse();
        if(users.isEmpty()){
            throw new ResourceNotFoundException("No users found");
        }

        System.out.println("Users: " + users);

        return users.stream()
                .map(user -> modelMapper.map(user, UserDTO.class))
                .toList();
    }

    public UserDTO addNewUser(UserDTO userDTO) {

        try {

            Users user = modelMapper.map(userDTO, Users.class);

            user.setStatus(UserStatus.PENDING);
            user.setCreatedOn(new Date());

            Users savedUser = userRepo.save(user);

            return modelMapper.map(savedUser, UserDTO.class);

        }
        catch (DataIntegrityViolationException ex) {

            String message = ex.getMostSpecificCause().getMessage();

            if (message.contains("username")) {
                throw new ApiException("Username already taken", ErrorCode.BAD_REQUEST);
            }

            if (message.contains("email")) {
                throw new ApiException("Email already exists", ErrorCode.BAD_REQUEST);
            }

            throw new ApiException("DB Error", ErrorCode.BAD_REQUEST);

        }
        catch (Exception ex) {
              throw new ApiException("Internal server error", ErrorCode.INTERNAL_ERROR);
        }
    }

    public UpdateUserDTO updateUser(Long id, UpdateUserDTO userDTO) {

        try {
            if (id == null) {
                throw new ApiException("User ID is required", ErrorCode.BAD_REQUEST);
            }

            Users existingUser = userRepo.findByIdAndDeletedFalse(id)
                    .orElseThrow(() -> new ApiException("User not found", ErrorCode.NOT_FOUND));

            modelMapper.getConfiguration().setSkipNullEnabled(true);

            modelMapper.map(userDTO, existingUser);

            existingUser.setModifiedOn(new Date());

            Users savedUser = userRepo.save(existingUser);

            return modelMapper.map(savedUser, UpdateUserDTO.class);

        }
        catch (DataIntegrityViolationException ex) {

            String message = ex.getMostSpecificCause().getMessage();

            if (message.contains("username")) {
                throw new ApiException("Username already taken", ErrorCode.BAD_REQUEST);
            }

            if (message.contains("email")) {
                throw new ApiException("Email already exists", ErrorCode.BAD_REQUEST);
            }

            throw new ApiException("DB Error", ErrorCode.BAD_REQUEST);

        }
        catch (Exception ex) {
        ex.printStackTrace(); // 👈 DEBUG

        throw new ApiException("Internal server error", ErrorCode.INTERNAL_ERROR);
        }
    }


    public void deleteUserById(Long id) {

        try {
            if (id == null) {
                throw new ApiException("User ID is required", ErrorCode.BAD_REQUEST);
            }

            if (!userRepo.existsById(id)) {
                throw new ApiException("User not found", ErrorCode.NOT_FOUND);
            }

            userRepo.deleteById(id);

        } catch (ApiException ex) {
            throw ex;

        } catch (Exception ex) {
            throw new ApiException("Internal server error", ErrorCode.INTERNAL_ERROR);
        }
    }

    public List<UserDTO> searchUsersByParams( String firstName, String lastName, String middleName, String username, String email, String role, UserStatus status){

        List<Users> users = userRepo.searchUsers(firstName, lastName, middleName,username,email,role,status);
        if(users.isEmpty()){
            throw new ResourceNotFoundException("No users found");
        }

        System.out.println("Users: " + users);

        return users.stream()
                .map(user -> modelMapper.map(user, UserDTO.class))
                .toList();
    }


}
