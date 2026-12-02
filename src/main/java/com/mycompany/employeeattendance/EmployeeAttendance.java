
package com.mycompany.employeeattendance;

class Employee {
    int employeeId;
    String name;
    String department;
    int daysPresent;
    
    public void markAttendance() {
    daysPresent++;
}
    
    int daysAbsent = 0;

public void markAbsence() {
    daysAbsent++;
}

    public int getTotalDays() {
    return daysPresent + daysAbsent;
}

    public String displayAttendance() {
    return "Days Present: " + this.daysPresent +
           "\nDays Absent: " + this.daysAbsent;
}

    public Employee(int employeeId, String name, String department, int daysPresent) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.daysPresent = daysPresent;
        
        
    }

    public String getName() {
        return name;
    }

    public String displayEmployeeInfo() {
        return "Employee ID: " + this.employeeId +
               "\nName: " + this.name +
               "\nDepartment: " + this.department +
               "\nDays Present: " + this.daysPresent +
                 "\nDays Absent: " + this.daysAbsent;
    }
}

public class EmployeeAttendance {
    public static void main(String[] args) {

        
        Employee emp = new Employee(101, "Abraham", "IT", 20);
        
emp.markAttendance();
emp.markAttendance();
emp.markAbsence();

System.out.println(emp.displayEmployeeInfo());
//System.out.println(emp.displayAttendance());
System.out.println("Total Working Days: " + emp.getTotalDays());

    }
}
