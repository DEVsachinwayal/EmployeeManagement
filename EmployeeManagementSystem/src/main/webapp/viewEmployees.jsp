<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Employee List</title>
    <style>
        table {
            border-collapse: collapse;
            width: 60%;
        }
        th, td {
            border: 1px solid black;
            padding: 8px;
            text-align: center;
        }
        th {
            background-color: #f2f2f2;
        }
        a {
            text-decoration: none;
            color: blue;
        }
        a:hover {
            color: darkblue;
        }
    </style>
</head>
<body>
    <h2>Employee List</h2>

    <%
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        try {
            Class.forName("oracle.jdbc.OracleDriver");
            con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:orcl",
                    "c##sachin",
                    "123");

            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM emp1");
    %>

    <table>
        <tr>
            <th>ENO</th>
            <th>ENAME</th>
            <th>ESAL</th>
            <th>Action</th>
        </tr>

        <%
            while(rs.next()) {
        %>
        <tr>
            <td><%= rs.getInt("eno") %></td>
            <td><%= rs.getString("ename") %></td>
            <td><%= rs.getFloat("esal") %></td>
            <td>
                <a href="editEmployee.jsp?eno=<%= rs.getInt("eno") %>">Edit</a> |
                <a href="deleteEmployee?eno=<%= rs.getInt("eno") %>">Delete</a>
            </td>
        </tr>
        <%
            }
        %>
    </table>

    <%
        } catch(Exception e) {
            out.println("<h3 style='color:red'>Error: " + e.getMessage() + "</h3>");
        } finally {
            try { if(rs != null) rs.close(); } catch(Exception e) {}
            try { if(st != null) st.close(); } catch(Exception e) {}
            try { if(con != null) con.close(); } catch(Exception e) {}
        }
    %>

    <br>
    <a href="index.jsp">Back to Menu</a>
</body>
</html>
