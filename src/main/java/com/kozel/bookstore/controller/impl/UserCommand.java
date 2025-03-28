package com.kozel.bookstore.controller.impl;

import com.kozel.bookstore.controller.Command;
import com.kozel.bookstore.service.UserService;
import com.kozel.bookstore.service.dto.UserDto;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@RequiredArgsConstructor
public class UserCommand implements Command {

        private final UserService userService;


    @Override
        public String process(HttpServletRequest req){

                long id = Long.parseLong(req.getParameter("id"));
                UserDto user = userService.getById(id);

                req.setAttribute("user", user);

                return "jsp/user/user.jsp";

        }
    }

