package com.kozel.bookstore.service.dto;


import lombok.Data;


@Data
public class UserDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String login;
    private String password;
    private Role role;

    public enum Role {
        SUPER_ADMIN,
        ADMIN,
        MANAGER,
        CUSTOMER,
    }


    @Override
    public String toString() {
        return "User " + id +
                ": First name = " + firstName +
                ", Last name = " + lastName +
                ", Email = " + email +
                ", Login = " + login +
                ", Password = " + password +
                ", Role = " + role + "\n";
    }
}
