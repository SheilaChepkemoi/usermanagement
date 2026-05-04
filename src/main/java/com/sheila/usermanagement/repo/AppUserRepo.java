package com.sheila.usermanagement.repo;

import com.sheila.usermanagement.model.AppUsers;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface AppUserRepo extends JpaRepository<AppUsers, Long> {

    AppUsers findAppUsersByEmail(String email);

    boolean existsByUsername(String username);
}
