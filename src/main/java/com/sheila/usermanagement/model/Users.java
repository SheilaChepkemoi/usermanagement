package com.sheila.usermanagement.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.sheila.usermanagement.enums.UserStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.SQLDelete;


import java.util.Date;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@SQLDelete(sql = "UPDATE usermanagement.users SET is_deleted = true, deleted_on = CURRENT_TIMESTAMP WHERE id = ?")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users", schema = "usermanagement")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "is_deleted")
    private boolean deleted = false;
    private String firstName;
    private String middleName;
    private String lastName;
    @Column(unique = true, nullable = false)
    private String username;
    private String email;
    @Enumerated(EnumType.STRING)
    private UserStatus status;
    private String role;
    private Date createdOn;
    private Date modifiedOn;
    private Date deletedOn;

}
