package com.app8.project;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@WebServlet("/deleteEmployee")
public class DeleteEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Full HTML structure
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Delete Employee</title>");
        out.println("</head>");
        out.println("<body>");

        try {
            // 1️⃣ Get Employee number from request
            int eno = Integer.parseInt(request.getParameter("eno"));

            // 2️⃣ Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.OracleDriver");

            // 3️⃣ Create DB connection
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:orcl",
                    "c##sachin",
                    "123");

            // 4️⃣ Prepare delete statement
            PreparedStatement pst = con.prepareStatement(
                    "DELETE FROM emp1 WHERE eno = ?");

            pst.setInt(1, eno);

            // 5️⃣ Execute delete
            int count = pst.executeUpdate();

            if (count > 0) {
                out.println("<h3 style='color:green'>Employee Deleted Successfully!</h3>");
            } else {
                out.println("<h3 style='color:red'>Employee Not Found!</h3>");
            }

            // 6️⃣ Close connection
            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }

        // 7️⃣ Back to Menu link
        out.println("<br><a href='index.jsp'>Go Back to Menu</a>");

        out.println("</body>");
        out.println("</html>");
    }
}
