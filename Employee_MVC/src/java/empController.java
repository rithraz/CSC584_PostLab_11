/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.RequestDispatcher;
import person.bean.staff;
import util.DBConnection;
import java.sql.Statement;



@WebServlet("/emp.controller")
public class empController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet empController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet empController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String access = request.getParameter("access");
        String empName = request.getParameter("empName");
        int empSalary = Integer.parseInt(request.getParameter("empSalary")) ;
        String empDesignation = request.getParameter("empDesignation");
        
        //create staff object
        staff st = new staff(0,empName, empSalary, empDesignation);
        
         if (access.equalsIgnoreCase("addEmployee")) {    
            int id = 0;
            String sql = "SELECT * FROM STAFF";
            
            try (Connection conn = DriverManager.getConnection("jdbc:derby://localhost:1527/emp", "app", "app");
                 Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery(sql)) {
                 
                while (rs.next()) {
                    id = rs.getInt("id");
                }
            } catch (Exception e) {
                e.printStackTrace();
                RequestDispatcher dispatcher = request.getRequestDispatcher("/error.jsp");
                dispatcher.forward(request, response);
                return;
            }
            
            id++;
            
            String query = "INSERT INTO STAFF(id, name, salary, designation) VALUES (?, ?, ?, ?)";
            
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {
                 
                stmt.setInt(1, id);
                stmt.setString(2,empName);
                stmt.setInt(3, empSalary);
                stmt.setString(4, empDesignation);
                
                stmt.executeUpdate();
                
                request.setAttribute("successMessage", "Employee " + empName + " has been added successfully!");
                RequestDispatcher dispatcher = request.getRequestDispatcher("viewEmp.jsp");
                dispatcher.forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                RequestDispatcher dispatcher = request.getRequestDispatcher("/error.jsp");
                dispatcher.forward(request, response);
            }
        }
        else if (access.equalsIgnoreCase("editEmployee")) {
            int id = Integer.parseInt(request.getParameter("id"));
            
            String query = "UPDATE STAFF SET name = ?, salary = ?, designation = ? WHERE id = ?";
            
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(query)) {
                 
                stmt.setString(1, empName);
                stmt.setInt(2, empSalary);
                stmt.setString(3, empDesignation);
                stmt.setInt(4, id);
                
                stmt.executeUpdate();
                
                RequestDispatcher dispatcher = request.getRequestDispatcher("viewEmp.jsp");
                dispatcher.forward(request, response);
                
            } catch (Exception e) {
                e.printStackTrace();
                RequestDispatcher dispatcher = request.getRequestDispatcher("/error.jsp");
                dispatcher.forward(request, response);
            }
        }
    }



    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
