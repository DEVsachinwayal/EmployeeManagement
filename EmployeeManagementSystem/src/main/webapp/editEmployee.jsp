<%@ page import="java.sql.*" %>
<%
int eno = Integer.parseInt(request.getParameter("eno"));

Class.forName("oracle.jdbc.OracleDriver");
Connection con = DriverManager.getConnection(
    "jdbc:oracle:thin:@localhost:1521:orcl",
    "c##sachin",
    "123");

PreparedStatement pst = con.prepareStatement(
    "select * from emp1 where eno=?");
pst.setInt(1, eno);
ResultSet rs = pst.executeQuery();
rs.next();
%>

<h2>Edit Employee</h2>

<form action="updateEmployee" method="post">
    <input type="hidden" name="eno" value="<%= rs.getInt(1) %>">

    Name: <input type="text" name="ename" value="<%= rs.getString(2) %>"><br><br>
    Salary: <input type="text" name="esal" value="<%= rs.getFloat(3) %>"><br><br>

    <input type="submit" value="Update">
</form>
