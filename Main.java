package com.ems.main;

import com.ems.dao.EmployeeDAO;
import com.ems.model.Employee;
import java.util.List;


public class Main {
    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // INSERT
        dao.addEmployee(new Employee(
                "Amit",
                "amit@gmail.com",
                "IT",
                50000
        ));

        // READ
        dao.getAllEmployees().forEach(e ->
                System.out.println(
                        e.getId() + " " +
                        e.getName() + " " +
                        e.getEmail() + " " +
                        e.getDepartment() + " " +
                        e.getSalary()
                )
        );

        // UPDATE
        dao.updateEmployeeSalary(1, 60000);

        // DELETE
        dao.deleteEmployee(1);
    }
}
