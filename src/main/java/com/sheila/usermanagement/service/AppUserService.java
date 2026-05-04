package com.sheila.usermanagement.service;

import com.sheila.usermanagement.model.AppUsers;

import com.sheila.usermanagement.repo.AppUserRepo;
import com.sheila.usermanagement.utils.enums.ErrorCode;
import com.sheila.usermanagement.utils.exceptions.ApiException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Date;


@Service
public class AppUserService implements UserDetailsService {


    private final PasswordEncoder passwordEncoder;
    private final AppUserRepo userRepository;

    public AppUserService(PasswordEncoder passwordEncoder, AppUserRepo userRepository) {
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        AppUsers appUser = userRepository.findAppUsersByEmail(email);
        if (appUser == null) {
            throw new UsernameNotFoundException("User Not Found with username: " + email);
        }
        return new org.springframework.security.core.userdetails.User(
                appUser.getEmail(),
                appUser.getPassword(),
                Collections.emptyList()
        );


    }

    public AppUsers addNewAppUser(AppUsers appUsers){

        try {
            appUsers.setPassword(passwordEncoder.encode(appUsers.getPassword()));
            AppUsers newUser = userRepository.save(appUsers);
            return newUser;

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


}
