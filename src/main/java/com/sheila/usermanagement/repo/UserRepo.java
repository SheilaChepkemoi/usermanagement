package com.sheila.usermanagement.repo;

import com.sheila.usermanagement.enums.UserStatus;
import com.sheila.usermanagement.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepo extends JpaRepository<Users, Long> {

    boolean existsByUsername(String username);

    Optional<Users> findByIdAndDeletedFalse(Long id);

    List<Users> findAllByDeletedFalse();

    @Query("""
SELECT u FROM Users u
WHERE (u.deleted = false OR u.deleted IS NULL)

AND (:firstName IS NULL OR 
     CAST(u.firstName AS string) ILIKE CONCAT('%', CAST(:firstName AS string), '%'))

AND (:lastName IS NULL OR 
     CAST(u.lastName AS string) ILIKE CONCAT('%', CAST(:lastName AS string), '%'))

AND (:middleName IS NULL OR 
     CAST(u.middleName AS string) ILIKE CONCAT('%', CAST(:middleName AS string), '%'))

AND (:username IS NULL OR 
     CAST(u.username AS string) ILIKE CONCAT('%', CAST(:username AS string), '%'))

AND (:email IS NULL OR 
     CAST(u.email AS string) ILIKE CONCAT('%', CAST(:email AS string), '%'))

AND (:role IS NULL OR u.role = :role)

AND (:status IS NULL OR u.status = :status)
""")
    List<Users> searchUsers(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName,
            @Param("middleName") String middleName,
            @Param("username") String username,
            @Param("email") String email,
            @Param("role") String role,
            @Param("status") UserStatus status
    );
    }
