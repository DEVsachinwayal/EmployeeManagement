package com.app8.project;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/menuController")
public class MenuControllerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String choice = request.getParameter("choice");

        switch(choice) {

            case "1":
                response.sendRedirect("addEmployee.jsp");
                break;

            case "2":
                response.sendRedirect("updateForm.jsp");
                break;

            case "3":
                response.sendRedirect("deleteForm.jsp");
                break;

            case "4":
                response.sendRedirect("viewEmployees.jsp");
                break;

            case "5":
                response.getWriter().println("<h3>Thank You!</h3>");
                break;

            default:
                response.getWriter().println("<h3>Invalid Option</h3>");
        }
    }
}
