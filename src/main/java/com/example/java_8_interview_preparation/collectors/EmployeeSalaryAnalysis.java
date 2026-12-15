package com.example.java_8_interview_preparation.collectors;

import com.example.java_8_interview_preparation.model.Employee;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Employee salary analysis using Java Stream API and Collectors.
 */
public class EmployeeSalaryAnalysis {

    //// Q001 - Find one highest-paid employee per department.
    public static Map<String, Optional<Employee>> findHighestPaidEmployeeByDepartment(List<Employee> employee) {

        return employee.stream().
                collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparingDouble(Employee::getSalary)
                        )
                ));
    }

    //// Q001 - Find all highest-paid employees per department (two-pass).
    public static Map<String, List<Employee>>
    findHighestPaidEmployeesByDepartment(List<Employee> employee) {
        // 1 find department highest salary
        Map<String, Double> maxSalaryByDepartment =
                employee.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDepartment,
                Collectors.collectingAndThen(
                        Collectors.maxBy(
                                Comparator.comparingDouble(Employee::getSalary)
                        ),
                        Optional -> Optional.get().getSalary()
                )
                        ));
        // 2 then employees in that department with that salary


        return employee.stream().
                filter(e -> e.getSalary() == maxSalaryByDepartment.get(e.getDepartment())).collect(Collectors.groupingBy(Employee::getDepartment));

    }

////     Q001 - Find all highest-paid employees per department (single grouping).
    //Can we solve this using a single groupingBy() operation with a downstream collector, without performing two separate stream traversals?
    public static Map<String, List<Employee>>
    findHighestPaidEmployeesByDepartmentWithSingleOperation(List<Employee> employee) {

        return employee.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                departmentEmployees -> {

                                    // Step 1: Find maximum salary
                                    double maxSalary = departmentEmployees.stream().
                                            mapToDouble(Employee::getSalary).max().getAsDouble();
                                    // Step 2: Filter employees having maximum salary
                                    // &
                                    // Step 3: Return List<Employee>
                                    return departmentEmployees.stream().
                                            filter(
                                                    e -> e.getSalary() == maxSalary)
                                            .collect(Collectors.toList());

                                }
                        )
                ));
    }

////  // Q002 - Find employees belonging to top 2 distinct salary levels per department.
    //Find the top 2 distinct salary levels in each department
    // and return all employees belonging to those salary levels.

    public static Map<String, List<Employee>>
    findTop2DistinctSalaryByDepartment(List<Employee> employee) {

        return employee.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                Collectors.collectingAndThen(Collectors.toList(),
                        departmentEmployees -> {

                    Set<Double> lstSalary = departmentEmployees.stream()
                            .map(Employee::getSalary)
                            .distinct().
                            sorted(Comparator.reverseOrder()).
                            limit(2).collect(Collectors.toSet());
                    return departmentEmployees.stream().
                            filter(s -> lstSalary.contains(s.getSalary())).collect(Collectors.toList());
                })));
    }


    public static void main(String[] args) {

        List<Employee> employee = Arrays.asList(
                new Employee(1, "Amit", "IT", 80000),
                new Employee(2, "Rahul", "HR", 60000),
                new Employee(3, "Priya", "IT", 95000),
                new Employee(4, "Neha", "HR", 75000),
                new Employee(5, "Raj", "Finance", 90000),
                new Employee(6, "Karan", "IT", 95000),
                new Employee(7, "Simran", "Finance", 85000)
        );
        System.out.println(findHighestPaidEmployeeByDepartment(employee));

        System.out.println(findHighestPaidEmployeesByDepartment(employee));

        System.out.println(findHighestPaidEmployeesByDepartmentWithSingleOperation(employee));

        System.out.println(findTop2DistinctSalaryByDepartment(employee));
    }
}
