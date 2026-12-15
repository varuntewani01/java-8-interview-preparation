# Q002 – Find Top 2 Distinct Salary Levels in Each Department

**Category:** Java 8 – Stream API / Collectors  
**Difficulty:** Medium–Hard  
**Status:** Implemented – Pending Unit Tests

**Concepts Covered:**
- `Collectors.groupingBy()`
- `Collectors.collectingAndThen()`
- `Collectors.toList()`
- `map()`
- `distinct()`
- `sorted()`
- `Comparator.reverseOrder()`
- `limit()`
- `filter()`
- `Set`

## 1. Problem Statement

Given a list of employees belonging to different departments, find the top 2 distinct salary levels in each department and return all employees earning salaries belonging to those two levels.

If multiple employees have the same salary, include all of them.

## 2. Sample Input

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

## 3. Expected Output

```text
IT:
    Priya -> 95000
    Karan -> 95000
    Amit  -> 80000

HR:
    Neha  -> 75000
    Rahul -> 60000

Finance:
    Raj    -> 90000
    Simran -> 85000
```

## 4. Requirements

1. Group employees by department.
2. Extract distinct salary values within each department.
3. Sort salaries in descending order.
4. Select the top 2 distinct salary levels.
5. Return all employees earning salaries matching those levels.
6. Handle duplicate salaries correctly.

## 5. Java Implementation

**Method:** `findTop2DistinctSalaryByDepartment()`

```java
public static Map<String, List<Employee>>
findTop2DistinctSalaryByDepartment(List<Employee> employees) {

    return employees.stream()
            .collect(Collectors.groupingBy(
                    Employee::getDepartment,
                    Collectors.collectingAndThen(
                            Collectors.toList(),
                            departmentEmployees -> {

                                Set<Double> topSalaries =
                                        departmentEmployees.stream()
                                                .map(Employee::getSalary)
                                                .distinct()
                                                .sorted(Comparator.reverseOrder())
                                                .limit(2)
                                                .collect(Collectors.toSet());

                                return departmentEmployees.stream()
                                        .filter(employee ->
                                                topSalaries.contains(employee.getSalary())
                                        )
                                        .collect(Collectors.toList());
                            }
                    )
            ));
}
```

## 6. Approach Explanation

**Step 1 – Group employees by department**

```java
Collectors.groupingBy(Employee::getDepartment)
```

**Step 2 – Extract employee salaries**

```java
departmentEmployees.stream()
        .map(Employee::getSalary)
```

**Step 3 – Remove duplicate salaries**

```java
.distinct()
```

**Step 4 – Sort salaries in descending order**

```java
.sorted(Comparator.reverseOrder())
```

**Step 5 – Select top 2 distinct salary levels**

```java
.limit(2)
```

**Step 6 – Collect selected salaries into a Set**

```java
.collect(Collectors.toSet())
```

**Step 7 – Filter employees belonging to the selected salary levels**

```java
departmentEmployees.stream()
        .filter(employee -> topSalaries.contains(employee.getSalary()))
        .collect(Collectors.toList())
```

## 7. Important Interview Concepts

### Why distinct() before sorted()?

We need the top two distinct salary levels, not simply the two highest employee records.

Example:

```text
95000
95000
80000
75000
```

Without `distinct()`, selecting the top two records would return 95000 twice.

With `distinct()`, the result becomes:

```text
95000
80000
```

### Why use Set instead of List?

We only need to check whether an employee's salary belongs to the selected top two salary values.

`HashSet.contains()` offers O(1) expected lookup, whereas `List.contains()` takes O(k), where k is the number of selected salaries.

## 8. Complexity Analysis

Let:
- n = total number of employees.
- k = employees in a department.
- d = distinct salary values in a department.

| Operation | Complexity |
|---|---|
| Grouping employees | O(n) expected |
| Extract salaries and distinct | O(k) expected |
| Sorting distinct salaries | O(d log d) |
| Selecting top two | O(1) additional after sorting |
| Filtering employees | O(k) expected |

**Overall time complexity:** O(n log n) worst case.

**Space complexity:** O(n).

## 9. Edge Cases

- Empty employee list.
- Department having only one distinct salary.
- Department having exactly two distinct salaries.
- Multiple employees sharing the highest salary.
- Multiple employees sharing the second-highest salary.
- Department having more than two distinct salaries.
- Negative salary values.
- Null department or salary values.

## 10. Java Version Compatibility

The implementation uses:

```java
Stream.toList()
```

Not used in this solution currently, but worth knowing:

- `Stream.toList()` – Java 16+
- `Collectors.toList()` – Java 8+

The current implementation uses `Collectors.toList()` and is Java 8 compatible.

## 11. Interview Follow-up Questions

1. What is the difference between `distinct()` and `Set`?
2. Why should we apply `distinct()` before `limit()`?
3. What happens if a department has only one distinct salary?
4. How would you find the top 3 distinct salary levels?
5. How would you find the Nth-highest distinct salary?
6. How would you return only the salary values instead of employees?
7. Can you solve this without sorting?
8. What is the difference between `sorted()` and `max()`?
9. How would you optimize this for large datasets?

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