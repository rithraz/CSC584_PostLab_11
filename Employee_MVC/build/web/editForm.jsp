<%-- 
    Document   : editForm
    Created on : 7 Dec 2026, 11:00:25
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
        <h1>Edit Employee</h1>
        
        <form action="emp.controller"  method ="POST">
            
            <table border="0">
                <thead>
                    <tr>
                        <td>Name : </td>
                        <td><input type="text" name="empName" value="${param.name}" /></td>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Salary : </td>
                        <td><input type="text" name="empSalary" value="${param.salary}" /></td>
                    </tr>
                    <tr>
                        <td>Designation : </td>
                        <td><input type="text" name="empDesignation" value="${param.designation}" /></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td><input type="submit" value="Edit Save" name="submitForm" /></td>
                        <td><input type="hidden" name="access" value="editEmployee" /></td>
                        <input type="hidden" name="id" value="${param.id}" />


                    </tr>
                    
                </tbody>
            </table>

            
            
        </form>
    </body>
</html>
