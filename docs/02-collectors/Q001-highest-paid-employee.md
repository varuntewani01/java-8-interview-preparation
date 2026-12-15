# Q001 – Find the Highest-Paid Employee in Each Department

**Category:** Java 8 – Stream API / Collectors  
**Difficulty:** Medium  
**Status:** Implemented – Pending Unit Tests

**Concepts Covered:**
- `Collectors.groupingBy()`
- `Collectors.maxBy()`
- `Collectors.collectingAndThen()`
- `Comparator.comparingDouble()`
- `Optional`
- `Collectors.toList()`
- `filter()`
- `mapToDouble()`

## 1. Problem Statement

Given a list of employees belonging to different departments, find the highest-paid employee in each department using Java Streams.

Consider the following scenarios:

1. Return one employee having the highest salary in each department.
2. If multiple employees share the highest salary, return all employees having that salary.
3. Explore both single-grouping and two-pass approaches.

## 2. Employee Model

```java
public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    // Constructor, getters and toString()
}
```

## 3. Sample Input

```java
List<Employee> employees = Arrays.asList(
    new Employee(1, "Amit", "IT", 80000),
    new Employee(2, "Rahul", "HR", 60000),
    new Employee(3, "Priya", "IT", 95000),
    new Employee(4, "Neha", "HR", 75000),
    new Employee(5, "Raj", "Finance", 90000),
    new Employee(6, "Karan", "IT", 95000),
    new Employee(7, "Simran", "Finance", 85000)
);
```

## 4. Expected Output

```text
IT       -> Priya (95000), Karan (95000)
HR       -> Neha (75000)
Finance  -> Raj (90000)
```

## 5. Approach 1 – Return One Highest-Paid Employee

**Method:** `findHighestPaidEmployeeByDepartment()`

```java
public static Map<String, Optional<Employee>>
findHighestPaidEmployeeByDepartment(List<Employee> employees) {

    return employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.maxBy(
                            Comparator.comparingDouble(Employee::getSalary)
                    )
            ));
}
```

**Explanation:**

1. `groupingBy()` groups employees by department.
2. `maxBy()` finds the employee with the maximum salary in each group.
3. `Comparator.comparingDouble()` compares employee salaries.
4. `Optional<Employee>` represents the possibility of no maximum element.

**Important:** This approach returns one maximum employee, not every employee tied at the maximum.

## 6. Approach 2 – Return All Highest-Paid Employees (Two-Pass)

**Method:** `findHighestPaidEmployeesByDepartment()`

**Step 1:** Calculate the maximum salary per department.

```java
Map<String, Double> maxSalaryByDepartment =
        employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.collectingAndThen(
                                Collectors.maxBy(
                                        Comparator.comparingDouble(Employee::getSalary)
                                ),
                                optional -> optional.get().getSalary()
                        )
                ));
```

**Step 2:** Filter employees matching their department's maximum salary.

```java
return employees.stream()
        .filter(employee ->
                Double.compare(
                        employee.getSalary(),
                        maxSalaryByDepartment.get(employee.getDepartment())
                ) == 0
        )
        .collect(Collectors.groupingBy(Employee::getDepartment));
```

**Explanation:**

- First traversal calculates the maximum salary for every department.
- Second traversal filters all employees whose salary matches that maximum.
- Duplicate maximum salaries are retained.

## 7. Approach 3 – Return All Highest-Paid Employees (Single Grouping)

**Method:** `findHighestPaidEmployeesByDepartmentWithSingleGrouping()`

```java
public static Map<String, List<Employee>>
findHighestPaidEmployeesByDepartmentWithSingleGrouping(List<Employee> employees) {

    return employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.collectingAndThen(
                            Collectors.toList(),
                            departmentEmployees -> {

                                double maxSalary = departmentEmployees.stream()
                                        .mapToDouble(Employee::getSalary)
                                        .max()
                                        .getAsDouble();

                                return departmentEmployees.stream()
                                        .filter(employee ->
                                                Double.compare(
                                                        employee.getSalary(),
                                                        maxSalary
                                                ) == 0
                                        )
                                        .collect(Collectors.toList());
                            }
                    )
            ));
}
```

**Explanation:**

1. `groupingBy()` groups employees by department.
2. `Collectors.toList()` collects all employees belonging to each department.
3. `collectingAndThen()` applies a finishing transformation to each department's list.
4. `mapToDouble()` extracts salaries.
5. `max()` calculates the maximum salary.
6. `filter()` retains all employees having that salary.

**Important:** This uses one outer `collect()` operation, but it still traverses each department's employee list twice inside the finisher.

## 8. Comparison of Approaches

| Approach | Return type | Handles ties |
|---|---|---|
| `groupingBy() + maxBy()` | `Map<String, Optional<Employee>>` | No |
| Two-pass approach | `Map<String, List<Employee>>` | Yes |
| Single grouping + finisher | `Map<String, List<Employee>>` | Yes |

## 9. Complexity Analysis

Let `n` represent the total number of employees.

| Approach | Time complexity | Space complexity |
|---|---|---|
| Approach 1 | O(n) expected | O(n) |
| Approach 2 | O(n) expected | O(n) |
| Approach 3 | O(n) expected | O(n) |

The complexity assumes ordinary HashMap operations and excludes pathological hash collisions.

## 10. Edge Cases

- Empty employee list.
- Only one employee in the list.
- Multiple employees with the same maximum salary.
- Departments containing different numbers of employees.
- Negative salaries.
- Null department values.
- Null employee entries.

## 11. Interview Follow-up Questions

1. What is the difference between `max()` and `Collectors.maxBy()`?
2. Why does `maxBy()` return an Optional?
3. What happens when multiple employees have the same maximum salary?
4. How would you return all employees having the maximum salary?
5. Explain `Collectors.collectingAndThen()`.
6. What is the difference between a Collector and a Comparator?
7. Can this problem be solved without `groupingBy()`?
8. What happens if the employee list is empty?
9. How would you optimize this for a very large employee dataset?

## 12. Implementation Reference

**Java class:** `EmployeeSalaryAnalysis.java`

**Package:** `com.example.java_8_interview_preparation.collectors`

## 13. Progress Tracker

- [x] Problem understood
- [x] Implementation completed
- [ ] Unit tests written
- [x] Code reviewed
- [x] Complexity analysed
- [ ] Interview follow-ups completed
- [ ] Committed to GitHub