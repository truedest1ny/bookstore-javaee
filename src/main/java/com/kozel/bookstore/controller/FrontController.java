package com.kozel.bookstore.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;

import java.io.IOException;

@Log4j2
@WebServlet("/controller")
public class FrontController extends HttpServlet {



    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String commandParameter = req.getParameter("command");

        try {
            Command command = CommandFactory.INSTANCE.get(commandParameter);

            CommandResult result = command.process(req);
            req.getRequestDispatcher(result.getPage()).forward(req, resp);

        } catch (Exception e){

            log.error(e.getMessage());
            String id = req.getParameter("id");

            req.setAttribute("id", id);
            req.setAttribute("command", commandParameter);

            Command command = CommandFactory.INSTANCE.get("error");
            CommandResult result = command.process(req, e);

            resp.setStatus(result.getStatusCode());
            req.getRequestDispatcher(result.getPage()).forward(req, resp);

        }

    }
}
