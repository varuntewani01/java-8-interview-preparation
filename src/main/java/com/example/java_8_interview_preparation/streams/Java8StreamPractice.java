package com.example.java_8_interview_preparation.streams;

import com.example.java_8_interview_preparation.model.Employee;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Java8StreamPractice {
    public static void main(String[] args) {

        // 1. ARRAY TO STREAM
        Integer[] arr = {10, 20, 30, 40};
        Stream<Integer> arrayStream = Arrays.stream(arr);

        // Primitive array to stream
        int[] nums = {10, 20, 30};
        IntStream intStream = Arrays.stream(nums);

        //2. STRING TO STREAM
        String str = "banana";

        //String characters to Stream<Character>
        List<Character> characters = str.chars().
                mapToObj(c -> (char) c).collect(Collectors.toList());

        // String words to Stream<String>
        String sentence = "Java Spring boot";
        String[] words = sentence.split(" ");
        Stream<String> wordStream = Arrays.stream(words);

        // 3.STREAM TO LIST
        List<Integer> lst = Arrays.stream(nums).boxed().
                collect(Collectors.toList());

        // 4. LIST TO ARRAY
        Integer[] resultArray = lst.toArray(new Integer[0]);

        //5. FILTER EVEN NUMBERS
        List<Integer> even = lst.stream().
                filter(i -> i % 2 == 0).collect(Collectors.toList());

        //6. SQUARE EACH NUMBER
        List<Integer> square = lst.stream().
                map(i -> i * i).
                collect(Collectors.toList());

        //7. FLATMAP - FLATTEN NESTED LIST
        List<List<Integer>> nested = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));

        List<Integer> flattened = nested.stream().flatMap(Collection::stream).collect(Collectors.toList());

//8. CHARACTER FREQUENCY
        Map<Character, Long> frequency = str.chars().
                mapToObj(c -> (char) c).
                collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new
                        , Collectors.counting()
                ));

//9. SORT MAP BY VALUE DESCEDNING
        List<Character> sortedByFrequency =
                frequency.entrySet().stream().
                        sorted(
                                (e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                        .map(Map.Entry::getKey).
                        collect(Collectors.toList());

        //10. FIND DUPLICATES
        List<Integer> values = Arrays.asList(1, 2, 2, 3, 3, 4);
        Set<Integer> set = new HashSet<>();
        List<Integer> duplicates = values.stream().distinct().
                filter(x -> !set.add(x)).
                collect(Collectors.toList());

        // 11. GROUP EMPLOYEES BY DEPARTMENT
        List<Employee> employees = Arrays.asList(
                new Employee(1, "A", "IT", 100000),
                new Employee(2, "B", "HR", 60000),
                new Employee(3, "C", "IT", 120000),
                new Employee(4, "D", "HR", 70000)
        );

        Map<String, List<Employee>>
                byDepartment = employees.stream().
                collect(Collectors.
                        groupingBy(
                                Employee::getDepartment));

        // 12. COUNT EMPLOYEES BY DEPARTMENT
        Map<String, Long> countByDepartment =
                employees.stream().
                        collect(Collectors.
                                groupingBy(Employee::getDepartment, Collectors.counting()));

        // 13. HIGHEST PAID EMPLOYEE
        Optional<Employee> highestPaid = employees.stream().max(Comparator.comparingDouble(Employee::getSalary));

        // 14. SECOND HIGHEST DISTINCT NUMBER
        Integer secondHighest = values.stream().distinct().
                sorted(Collections.reverseOrder()).
                skip(1).findFirst().orElse(null);


        // 15. FIRST NON-REPEATING CHARACTER
        Character firstNonRepeating =
                str.chars().mapToObj(c -> (char) c).
                        collect(Collectors.groupingBy(
                                Function.identity(),
                                LinkedHashMap::new,
                                Collectors.counting()))
                        .entrySet().stream().
                        filter(e -> e.getValue() == 1)
                        .map(Map.Entry::getKey).findFirst().orElse(null);

        System.out.println("Characters: " + characters);
        System.out.println("Flattened: " + flattened);
        System.out.println("Frequency: " + frequency);
        System.out.println("Frequency sorted: " + sortedByFrequency);
        System.out.println("Duplicates: " + duplicates);
        System.out.println("Department count: " + countByDepartment);
        System.out.println("Highest paid: " + highestPaid.orElse(null));
        System.out.println("Second highest: " + secondHighest);
        System.out.println("First non-repeating: " + firstNonRepeating);


    }
}

