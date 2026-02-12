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

@WebServlet("/updateEmployee")
public class UpdateEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Full HTML structure
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Update Employee</title>");
        out.println("</head>");
        out.println("<body>");

        try {
            // 1️⃣ Read form parameters
            int eno = Integer.parseInt(request.getParameter("eno"));
            float esal = Float.parseFloat(request.getParameter("esal"));

            // 2️⃣ Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.OracleDriver");

            // 3️⃣ Establish DB connection
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:orcl",
                    "c##sachin",
                    "123");

            // 4️⃣ Prepare SQL update statement
            PreparedStatement pst = con.prepareStatement(
                    "UPDATE emp1 SET esal = ? WHERE eno = ?");

            pst.setFloat(1, esal);
            pst.setInt(2, eno);

            // 5️⃣ Execute update
            int count = pst.executeUpdate();

            if (count > 0) {
                out.println("<h3 style='color:green'>Salary Updated Successfully!</h3>");
            } else {
                out.println("<h3 style='color:red'>Employee Not Found!</h3>");
            }

            // 6️⃣ Close connection
            con.close();

        } catch (Exception e) {
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        }

        // 7️⃣ Back to Menu button
        out.println("<br><a href='index.jsp'>Go Back to Menu</a>");

        out.println("</body>");
        out.println("</html>");
    }
}
