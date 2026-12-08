<%-- 
    Document   : empForm
    Created on : 7 Dec 2026, 10:42:25
    Author     : user
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Add New Employee</h1>
        
        <form action="emp.controller"  method ="POST">
            
            <table border="0">
                <thead>
                    <tr>
                        <td>Name : </td>
                        <td><input type="text" name="empName" value="" placeholder="Sonoo Jaiswal"/></td>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Salary : </td>
                        <td><input type="text" name="empSalary" value="" placeholder="85000"/></td>
                    </tr>
                    <tr>
                        <td>Description : </td>
                        <td><input type="text" name="empDesignation" value="" placeholder="Team Leader"/></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td><input type="submit" value="Save" name="submitForm" /></td>
                        <td><input type="hidden" name="access" value="addEmployee" /></td>
                    </tr>
                    
                </tbody>
            </table>

            
            
        </form>
    </body>
</html>
