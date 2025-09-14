package org.example.service;

import org.example.entity.Employee;
import org.example.exception.EmployeeNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeService {
    List<Employee> li = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public void addEmployee(){
        System.out.println("Enter Employee Id");
        int id =sc.nextInt();
        System.out.println("Enter Employee Name");
        String name=sc.next();
        System.out.println("Enter Employee Age");
        int age=sc.nextInt();
        System.out.println("Enter Employee Salary");
        double salary =sc.nextDouble();
        li.add(new Employee(id,name,age,salary));
        System.out.println("Employee Added Successfully");
    }

    public void showEmployees(){
        for(Employee emp:li){
            System.out.println(emp);
        }
    }

    public void updateEmployee(int id){
        for(Employee e:li){
            if(e.getId()==id){
                System.out.println("Update Employee Id");
                e.setId(sc.nextInt());
                System.out.println("Update Employee Name");
                e.setName(sc.next());
                System.out.println("Update Employee Age");
                e.setAge(sc.nextInt());
                System.out.println("Update Employee Salary");
                e.getSalary(sc.nextDouble());
                System.out.println("employee updated successfully");
            }else{
                System.out.println("employee not found with the given id:"+id);
            }
        }
    }

    public void deleteEmployee(int empId){
        for(Employee emp:li) {
            if (emp.getId() == empId) {
                li.remove(emp);
                System.out.println("Employee Deleted Successfully");
                break;
            }else{
                throw new RuntimeException("Employee not found with the given id:"+empId);
            }
        }
    }
}
