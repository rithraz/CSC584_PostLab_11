/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package person.bean;

/**
 *
 * @author user
 */
public class staff implements java.io.Serializable {
    private int staffID;
    private String staffName;
    private int staffSalary;
    private String staffDesign;

    public staff(int staffID, String staffName, int staffSalary, String staffDesign) {
        this.staffID = staffID;
        this.staffName = staffName;
        this.staffSalary = staffSalary;
        this.staffDesign = staffDesign;
    }

    public staff() {
        this.staffID = 0;
        this.staffName = "";
        this.staffSalary = 0;
        this.staffDesign = "";
    }

    public int getStaffID() {
        return staffID;
    }

    public void setStaffID(int staffID) {
        this.staffID = staffID;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public int getStaffSalary() {
        return staffSalary;
    }

    public void setStaffSalary(int staffSalary) {
        this.staffSalary = staffSalary;
    }

    public String getStaffDesign() {
        return staffDesign;
    }

    public void setStaffDesign(String staffDesign) {
        this.staffDesign = staffDesign;
    }
    
    
    
    
   
}
