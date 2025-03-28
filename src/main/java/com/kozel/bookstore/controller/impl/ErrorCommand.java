package com.kozel.bookstore.controller.impl;

import com.kozel.bookstore.controller.Command;
import jakarta.servlet.http.HttpServletRequest;

public class ErrorCommand implements Command {

    @Override
    public String process(HttpServletRequest req) {
        return "jsp/error/error.jsp";
    }
}
