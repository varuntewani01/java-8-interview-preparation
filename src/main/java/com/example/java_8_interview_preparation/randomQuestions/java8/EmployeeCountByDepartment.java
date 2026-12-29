package com.example.java_8_interview_preparation.randomQuestions.java8;

import com.example.java_8_interview_preparation.model.Employee;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeCountByDepartment {
    private static Map<String,Long> findEmployeeCountInEachDepartment(List<Employee> employees){
        return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
    }

    /// Instead of counting employees by department, they want to group employees
    ///  by department and return a list of employees in each department.
private static Map<String,List<Employee>> findListOfEmployeeInEachDepartment(List<Employee> employees){
    return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
}
/// Group employees by department and calculate the average salary of each department.
private static Map<String,Double> findTheAvgSalaryInEachDepartment(List<Employee> employees){
    return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
}

///Group employees by department and find the highest-paid employee in each department.
private static Map<String, Employee> findTheHighestPaidEmployeeInEachDepartment(List<Employee> employees){
    return employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
            Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                    ,Optional::get )));

}
/// How would you use Java 8 Streams and flatMap()
/// to get one List<String> containing all employee names?

private static List<String> gettingFlattenAllEmployeeName(  List<List<String>> departments){
    return departments.stream().flatMap(List::stream).collect(Collectors.toList());
}

private static List<String> findDuplicateNames(List<String> lst){
    Set<String> set = new HashSet<>();
  //  lst.stream().filter(s->!set.add(s)).forEach(System.out::println);
    return lst.stream().filter(s->!set.add(s)).distinct().collect(Collectors.toList());
}


    public static void main(String[] args) {


        List<Employee> employees = Arrays.asList(
                new Employee(101, "John", "IT",2222.00),
                new Employee(102, "Mike", "HR",1233.00),
                new Employee(103, "David", "IT",9851.00),
                new Employee(104, "Sara", "HR",15151.00),
                new Employee(105, "Alex", "IT",45656.00)
        );

        System.out.println(findEmployeeCountInEachDepartment(employees));
        System.out.println(findListOfEmployeeInEachDepartment(employees));
        System.out.println(findTheAvgSalaryInEachDepartment(employees));
        System.out.println(findTheHighestPaidEmployeeInEachDepartment(employees));

        List<List<String>> departments = Arrays.asList(
                Arrays.asList("John", "Mike"),
                Arrays.asList("David", "Sara"),
                Arrays.asList("Alex")
        );
System.out.println(gettingFlattenAllEmployeeName(departments));
        List<String> names = Arrays.asList(
                "John", "Mike","Mike" ,"John", "David", "Mike", "Alex"
        );
        System.out.println(findDuplicateNames(names));

    }
}
