package com.kozel.bookstore.controller.impl;

import com.kozel.bookstore.controller.Command;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.dto.UserDtoShowing;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class UsersCommand implements Command {

    private final UserService userService;


    @Override
    public String process(HttpServletRequest req){


        List<UserDtoShowing> users = userService.getUsersDtoShort();

        req.setAttribute("users", users);

        return "jsp/user/users.jsp";


    }
}
