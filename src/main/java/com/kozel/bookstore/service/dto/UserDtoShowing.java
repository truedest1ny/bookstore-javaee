package com.kozel.bookstore.service.dto;

import lombok.Data;


@Data
public class UserDtoShowing {

    private Long id;
    private String email;
    private String login;
    private Role role;

    public enum Role {
        SUPER_ADMIN,
        ADMIN,
        MANAGER,
        CUSTOMER,
    }


    @Override
    public String toString() {
        return "User " + id + " :" +
                " E-mail - " + email +
                ", Login - " + login +
                ", Role - " + role + "\n";
    }
}
