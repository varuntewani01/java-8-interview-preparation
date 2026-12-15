package com.example.java_8_interview_preparation.collectors;

import com.example.java_8_interview_preparation.model.Employee;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Employee salary analysis using Java Stream API and Collectors.
 */
public class EmployeeSalaryAnalysis {

    /// / Q001 - Find one highest-paid employee per department.
    public static Map<String, Optional<Employee>> findHighestPaidEmployeeByDepartment(List<Employee> employee) {

        return employee.stream().
                collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparingDouble(Employee::getSalary)
                        )
                ));
    }

    /// / Q001 - Find all highest-paid employees per department (two-pass).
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

    /// /     Q001 - Find all highest-paid employees per department (single grouping).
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

    /// /  // Q002 - Find employees belonging to top 2 distinct salary levels per department.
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

    /// / Q003 – Approach 1:   Implement findSecondHighestDistinctSalary()
// Return all employees earning the second-highest distinct salary.
    public static List<Employee> findSecondHighestDistinctSalary(List<Employee> employee) {
        Optional<Double> secondHighestSalary = employee.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        if (secondHighestSalary.isEmpty())
            return Collections.emptyList();

        return employee.stream().filter(e -> Double.compare(e.getSalary(), secondHighestSalary.get()) == 0).collect(Collectors.toList());
    }

    /// / Q003 – Approach 2: Find the second-highest distinct salary without sorting.
    // We'll use a single traversal to identify the two highest distinct salary values.
    public static List<Employee> findSecondHighestDistinctSalaryWithoutSorting(
            List<Employee> employees) {

        double highestSalary = Double.NEGATIVE_INFINITY;
        double secondHighestSalary = Double.NEGATIVE_INFINITY;

        // TODO: Traverse employees and update both variables
        List<Double> lstSortedSalary = employees.stream().map(Employee::getSalary).distinct().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        highestSalary = lstSortedSalary.stream().findFirst().orElse(0.0);
        secondHighestSalary = lstSortedSalary.stream().skip(1).findFirst().orElse(0.0);
        // TODO: Return all employees earning secondHighestSalary
        if (secondHighestSalary == 0.0)
            return Collections.emptyList();

        double finalSecondHighestSalary = secondHighestSalary;
        return employees.stream().filter(e -> e.getSalary() == finalSecondHighestSalary).collect(Collectors.toList());
    }

    /// / Q003 – Traditional 2: Find the second-highest distinct salary without sorting.

    public static List<Employee> findSecondHighestDistinctSalaryWithoutSortingTraditionalLoop(List<Employee> employee) {
        double highestSalary = Double.NEGATIVE_INFINITY;
        double secondHighestSalary = Double.NEGATIVE_INFINITY;

        for (Employee e : employee) {
            if (e.getSalary() > highestSalary) {
                secondHighestSalary = highestSalary;
                highestSalary = e.getSalary();
            } else if (e.getSalary() > secondHighestSalary && e.getSalary() < highestSalary) {
                secondHighestSalary = e.getSalary();
            }
        }
        if (secondHighestSalary == Double.NEGATIVE_INFINITY) {
            return Collections.emptyList();
        }
        double finalSecondHighestSalary = secondHighestSalary;
        return employee.stream().filter(e -> e.getSalary() == finalSecondHighestSalary).collect(Collectors.toList());
    }

    /// / Q003 – Traditional 2: Find the second-highest distinct salary without java8.
    public static List<Employee> findSecondHighestDistinctSalaryWithoutSortingTraditionalInSingleLoop(List<Employee> employee) {
        double highestSalary = Double.NEGATIVE_INFINITY;
        double secondHighestSalary = Double.NEGATIVE_INFINITY;

        List<Employee> highestSalaryEmployees = new ArrayList<>();
        List<Employee> secondHighestSalaryEmployees = new ArrayList<>();

        for (Employee e : employee) {
            double salary = e.getSalary();

            if (salary > highestSalary) {

                secondHighestSalary = highestSalary;
                secondHighestSalaryEmployees = highestSalaryEmployees;

                highestSalary = salary;
                highestSalaryEmployees = new ArrayList<>();
                highestSalaryEmployees.add(e);
            } else if (Double.compare(salary, highestSalary) == 0) {
                highestSalaryEmployees.add(e);
            } else if (salary > secondHighestSalary) {
                secondHighestSalary = salary;
                secondHighestSalaryEmployees.clear();
                secondHighestSalaryEmployees.add(e);
            } else if (Double.compare(salary, secondHighestSalary) == 0) {
                secondHighestSalaryEmployees.add(e);
            }
        }

        return secondHighestSalaryEmployees;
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

        System.out.println(findSecondHighestDistinctSalary(employee));

        System.out.println(findSecondHighestDistinctSalaryWithoutSorting(employee));

        System.out.println(findSecondHighestDistinctSalaryWithoutSortingTraditionalLoop(employee));

        System.out.println(findSecondHighestDistinctSalaryWithoutSortingTraditionalInSingleLoop(employee));
    }
}
