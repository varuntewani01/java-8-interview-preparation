# Q003 – Find the Second-Highest Distinct Salary

## Problem Statement

Given a list of employees, find the employee(s) who earn the **second-highest distinct salary across the entire organization**, regardless of department.

Return all employees who earn that salary.

## Sample Input

| ID | Name | Department | Salary |
|---:|---|---|---:|
| 1 | Amit | IT | 80000 |
| 2 | Rahul | HR | 60000 |
| 3 | Priya | IT | 95000 |
| 4 | Neha | HR | 75000 |
| 5 | Raj | Finance | 90000 |
| 6 | Karan | IT | 95000 |
| 7 | Simran | Finance | 85000 |
| 8 | Arjun | IT | 80000 |

## Expected Output

```text
Raj - 90000.0
```

## Requirements

1. Find the second-highest **distinct** salary.
2. Return all employees earning that salary.
3. Handle duplicate salaries correctly.
4. Handle an empty employee list.
5. Handle lists containing fewer than two distinct salary values.
6. Explore both Java Stream API and traditional loop implementations.

## Concepts to Practice

- `Stream.map()`
- `distinct()`
- `sorted()`
- `skip()`
- `Comparator.reverseOrder()`
- `Collectors.toList()`
- `filter()`
- `Optional`
- Traditional for loop
- Maintaining multiple variables
- Java object references and collection management

---

## Implementation

**Java class:** `EmployeeSalaryAnalysis.java`

**Package:** `com.example.java_8_interview_preparation.collectors`

### Approach 1 – Java 8 Stream API with Sorting

**Method:** `findSecondHighestDistinctSalary()`

```java
public static List<Employee> findSecondHighestDistinctSalary(List<Employee> employee) {

    Optional<Double> secondHighestSalary = employee.stream()
            .map(Employee::getSalary)
            .distinct()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst();

    if (!secondHighestSalary.isPresent())
        return Collections.emptyList();

    return employee.stream()
            .filter(e -> Double.compare(e.getSalary(), secondHighestSalary.get()) == 0)
            .collect(Collectors.toList());
}
```

**Explanation:**

1. `map()` extracts employee salaries.
2. `distinct()` removes duplicate salary values.
3. `sorted(Comparator.reverseOrder())` sorts salaries in descending order.
4. `skip(1)` skips the highest salary.
5. `findFirst()` retrieves the second-highest distinct salary.
6. `Optional` handles cases where a second-highest salary does not exist.
7. A second stream filters employees earning that salary.

**Complexity:**

- Time: O(n log n)
- Auxiliary space: O(n)
- Java compatibility: Java 8+

### Approach 2 – Traditional For Loop with Two Traversals

**Method:** `findSecondHighestDistinctSalaryWithoutSortingTraditionalLoop()`

```java
public static List<Employee> findSecondHighestDistinctSalaryWithoutSortingTraditionalLoop(
        List<Employee> employee) {

    double highestSalary = Double.NEGATIVE_INFINITY;
    double secondHighestSalary = Double.NEGATIVE_INFINITY;

    for (Employee e : employee) {
        if (e.getSalary() > highestSalary) {
            secondHighestSalary = highestSalary;
            highestSalary = e.getSalary();
        } else if (e.getSalary() > secondHighestSalary
                && e.getSalary() < highestSalary) {
            secondHighestSalary = e.getSalary();
        }
    }

    if (secondHighestSalary == Double.NEGATIVE_INFINITY) {
        return Collections.emptyList();
    }

    double finalSecondHighestSalary = secondHighestSalary;

    return employee.stream()
            .filter(e -> Double.compare(e.getSalary(), finalSecondHighestSalary) == 0)
            .collect(Collectors.toList());
}
```

**Explanation:**

1. Initialize `highestSalary` and `secondHighestSalary` with `Double.NEGATIVE_INFINITY`.
2. Traverse the employee list using a traditional for loop.
3. If the current salary is greater than the highest salary:
    - Move the current highest salary into `secondHighestSalary`.
    - Update `highestSalary`.
4. Otherwise, if the current salary is between the highest and second-highest salaries, update `secondHighestSalary`.
5. After the first traversal, filter employees earning the second-highest salary.

**Important:** The condition `salary < highestSalary` ensures duplicate highest salaries are not treated as the second-highest distinct salary.

**Complexity:**

- First traversal: O(n)
- Second traversal: O(n)
- Total time: O(n)
- Auxiliary space: O(1), excluding the returned list.
- No sorting or intermediate salary collection.

### Approach 3 – Traditional For Loop with a Single Traversal

**Method:** `findSecondHighestDistinctSalaryWithoutSortingTraditionalInSingleLoop()`

```java
public static List<Employee> findSecondHighestDistinctSalaryWithoutSortingTraditionalInSingleLoop(
        List<Employee> employee) {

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
```

**Explanation:**

This approach maintains two salary variables and two employee lists.

- `highestSalary`: Tracks the highest salary found so far.
- `secondHighestSalary`: Tracks the second-highest distinct salary.
- `highestSalaryEmployees`: Stores employees earning the current highest salary.
- `secondHighestSalaryEmployees`: Stores employees earning the current second-highest salary.

**Important logic:**

1. When a new highest salary appears:
    - The previous highest salary becomes the second-highest salary.
    - The previous highest employee list becomes the second-highest employee list.
    - A new list is created for employees earning the new highest salary.

2. When another employee has the current highest salary:
    - Add the employee to `highestSalaryEmployees`.

3. When a new second-highest salary appears:
    - Update `secondHighestSalary`.
    - Clear the previous second-highest employee list.
    - Add the current employee.

4. When another employee earns the current second-highest salary:
    - Add the employee to `secondHighestSalaryEmployees`.

5. Return the second-highest employee list after completing the traversal.

**Important Java concept – Reference Assignment**

```java
secondHighestSalaryEmployees = highestSalaryEmployees;
```

This does not create a copy of the list. Both references point to the same list object.

Immediately afterwards:

```java
highestSalaryEmployees = new ArrayList<>();
```

A new list is created for the new highest salary.

The old list is now retained as the second-highest employee list. This is intentional and correct.

**Complexity:**

- Time: O(n)
- Auxiliary space: O(n) worst case because two employee lists are maintained.
- Only one traversal of the input list.
- No sorting, streams, or intermediate salary collection.

---

## Approach Comparison

| Approach | Technique | Traversals | Time Complexity | Auxiliary Space |
|---|---|---:|---:|---:|
| 1 | Stream API + sorting | 2 | O(n log n) | O(n) |
| 2 | Traditional loop + two variables | 2 | O(n) | O(1) |
| 3 | Traditional loop + two employee lists | 1 | O(n) | O(n) |

## Edge Cases to Verify

- [ ] Empty employee list
- [ ] Only one employee
- [ ] All employees have the same salary
- [ ] Exactly two distinct salary values
- [ ] Duplicate highest salaries
- [ ] Duplicate second-highest salaries
- [ ] Multiple employees earning the second-highest salary
- [ ] Negative salaries
- [ ] Zero salary

## Interview Follow-up Questions

1. What is the difference between highest salary and second-highest distinct salary?
2. Why must we use `distinct()` in the Stream API approach?
3. Can you solve this without sorting?
4. What is the difference between O(n log n) and O(n)?
5. Can you solve this using only one traversal?
6. Why do we need two employee lists in the single-pass implementation?
7. What happens when a new highest salary is found?
8. What is the difference between copying a list and assigning its reference?
9. What should happen when fewer than two distinct salaries exist?
10. How would you return only the second-highest salary instead of employees?

## Progress Tracker

- [x] Problem understood
- [x] Java implementation completed
- [x] Three approaches implemented
- [ ] Output verified for all approaches
- [ ] Edge cases verified
- [x] Explanation documented
- [x] Time and space complexity documented
- [ ] JUnit 5 tests (planned for later)
- [ ] GitHub commit