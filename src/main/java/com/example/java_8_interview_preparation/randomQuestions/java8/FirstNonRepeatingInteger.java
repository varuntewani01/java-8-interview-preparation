package com.example.java_8_interview_preparation.randomQuestions.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FirstNonRepeatingInteger {

    private static Integer getFirstNonRepeatingInteger(List<Integer> numbers){
        return numbers.stream().collect(
                Collectors.groupingBy(Function.identity(), LinkedHashMap::new
                , Collectors.counting()))
                .entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).findFirst().orElse(0);


    }

    private static Integer findSecondHighestDistinctNo(List<Integer> numbers){

        return numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
    }

    public static void main(String[] args) {
        List<Integer> numbers =
                Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3);

        System.out.println(getFirstNonRepeatingInteger(numbers));

        List<Integer> numbers1 =
                Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        //find the second-highest distinct number.
        List<Integer> numbers2 = Arrays.asList(10, 10, 10, 10);
        System.out.println(findSecondHighestDistinctNo(numbers1));
        System.out.println(findSecondHighestDistinctNo(numbers2 ));
    }
}
