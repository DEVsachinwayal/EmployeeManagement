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

@WebServlet("/InsertEmployee")
public class InsertEmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // Full HTML structure
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Insert Employee</title>");
        out.println("</head>");
        out.println("<body>");

        try {
            // 1️⃣ Read parameters from form
            int eno = Integer.parseInt(request.getParameter("eno"));
            String ename = request.getParameter("ename");
            float esal = Float.parseFloat(request.getParameter("esal"));

            // 2️⃣ Load Oracle JDBC Driver
            Class.forName("oracle.jdbc.OracleDriver");

            // 3️⃣ Establish DB connection
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:orcl", // hostname:port:SID
                    "c##sachin", // DB username
                    "123");      // DB password

            // 4️⃣ Prepare SQL statement
            PreparedStatement pst = con.prepareStatement(
                    "INSERT INTO emp1 (eno, ename, esal) VALUES (?, ?, ?)");

            pst.setInt(1, eno);
            pst.setString(2, ename);
            pst.setFloat(3, esal);

            // 5️⃣ Execute insert
            int rowCount = pst.executeUpdate();

            if (rowCount == 1) {
                out.println("<h3 style='color:green'>Employee Inserted Successfully!</h3>");
            } else {
                out.println("<h3 style='color:red'>Insertion Failed!</h3>");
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
