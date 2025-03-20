package com.kozel.bookstore.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/")
public class MainPageController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {


        PrintWriter writer = resp.getWriter();

        writer.print("""
                <html>
                <head>
                </head>
                <body>
                <table>
                     <tbody>
                           <tr>
                               <td><a href = "books">1. Books</a></td>
                           </tr>
                           <tr>
                               <td><a href = "users">2. Users</a></td>
                           </tr>
                     </tbody>
               </table>
               </body>
                </html>
                """
        );
    }
}
