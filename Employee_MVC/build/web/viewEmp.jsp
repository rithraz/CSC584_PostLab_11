

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.sql.*" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>View Employees</title>
        
    </head>
    <body>
        <h1>Employee Records</h1>
        
        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Salary</th>
                    <th>Designation</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <%
                    try {
                        Class.forName("org.apache.derby.jdbc.ClientDriver");
                        Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/emp", "app", "app");
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM STAFF");
                        
                        while (rs.next()) {
                            int id = rs.getInt("id");
                            String name = rs.getString("name");
                            int salary = rs.getInt("salary");
                            String designation = rs.getString("designation");
                %>
                <tr>
                    <td><%= id %></td>
                    <td><%= name %></td>
                    <td><%= salary %></td>
                    <td><%= designation %></td>
                    <td>
                        <!-- Link to editForm -->
                        <a href="editForm.jsp?id=<%= id %>&name=<%= name %>&salary=<%= salary %>&designation=<%= designation %>">Edit</a>
                    </td>
                </tr>
                <%
                        }
                        rs.close();
                        stmt.close();
                        conn.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                        out.println("<tr><td colspan='5' style='color:red;'>Error loading database records.</td></tr>");
                    }
                %>
            </tbody>
        </table>
        
        <br>
        <a href="empForm.jsp">Add New Employee</a>
    </body>
</html>
