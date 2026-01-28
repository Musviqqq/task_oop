import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Tasks {

    static void filterEvenNumbers(){
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> list = numbers.stream()
                .filter(e -> e % 2 == 0)
                .toList();
        System.out.println(list);
    }
    static void convertStringsToUppercase(){
        List<String> names = List.of("java","stream","api");
         names.stream()
                .map(String::toUpperCase)
                 .forEach(System.out::println);

    }
    static void countGreaterThanTen(){
        List<Integer> nums = List.of(5,10,15,20);
       Long count= nums.stream()
                .filter(num -> num >10)
                .count();
        System.out.println(count);

    }
    static void removeNullValues(){
        List<String> data = Arrays.asList("A",null,"B",null,"C");
        data.stream()
                .filter(e -> e != null)
                .forEach(System.out::println);
    }

    static void findFirstStartingWithA(){
        List<String> names = List.of("Bob","Alice","Andrew","Charlie");
        names.stream()
                .filter(name->name.startsWith("A"))
                .forEach(System.out::println);
    }

    static void squareAndSortNumbers(){
        List<Integer> numbers = List.of(3,1,4,2);
        List<Integer> nums=numbers.stream()
                .map(num->num*num)
                .toList();
        System.out.println(nums);
    }

    static void sumOfEvenNumbers(){
        List<Integer> numbers = List.of(1,2,3,4,5,6);
        Integer sumofEvens= numbers.stream()
                .filter(num->num%2==0)
                .reduce(0,Integer::sum);
        System.out.println(sumofEvens);
    }

    static void convertListToMap(){
        List<String> words = List.of("apple","banana","kiwi");
        Map<String, Integer> collect = words.stream()
                .collect(Collectors.toMap(word -> word, String::length));
        System.out.println(collect);

    }

    static void findMaximumValue(){
        List<Integer> numbers = List.of(10,50,30);
        int max = numbers.stream()
                .max(Integer::compareTo)
                .orElse(0);
        System.out.println(max);
    }

    static void groupStringsByLength(){
        List<String> words = List.of("a","bb","ccc","dd");
       Map <Integer,List<String>> grouped =words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(grouped);
    }
    static void partitionEvenAndOdd(){
        List<Integer> numbers = List.of(1,2,3,4,5);
        Map <String,List<Integer>> result=numbers.stream()
                .collect(Collectors.groupingBy(number -> number % 2 == 0?"cut":"tek"));
        System.out.println(result);
    }

    static void findDuplicateElements(){
        List<Integer> numbers = List.of(1,2,3,2,4,3,5);
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates =
                numbers.stream()
                        .filter(n -> !seen.add(n))
                        .collect(Collectors.toSet());
        System.out.println(duplicates);
    }

    static void flattenListOfLists(){
        List<List<String>> list = List.of(
                List.of("A","B"),
                List.of("C","D")
        );
        List<String> result = list.stream()
                .flatMap(Collection::stream)
                .toList();
        System.out.println(result);
    }

    static void sortEmployeesBySalary(){
        Employee emp1=new Employee("Ali",800.0);
        Employee emp2=new Employee("Bob",500.0);
        Employee emp3=new Employee("Charlie",900.0);

        List<Employee> employees=List.of(emp1,emp2,emp3);
        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach(System.out::println);
    }

    static void findAverageSalary(){
        Employee emp1=new Employee("Ali",800.0);
        Employee emp2=new Employee("Bob",500.0);
        Employee emp3=new Employee("Charlie",900.0);
        List<Employee> employees=List.of(emp1,emp2,emp3);
        Double collect = employees.stream()
                .collect(Collectors.averagingDouble(Employee::getSalary));
        System.out.println(collect);
    }

    static void printAllElements(){
        List<String> names = List.of("A","B","C");
        names.forEach(System.out::println);
    }

    static void filterNumbersGreaterThanFive(){
        List<Integer> numbers = List.of(1,4,6,8,2);
        List<Integer> list = numbers.stream()
                .filter(number -> number > 5)
                .toList();
        System.out.println("Elements greater than 5: "+list);
    }

    static void multiplyEachNumberByTwo(){
        List<Integer> numbers = List.of(1,2,3);
        List<Integer> list = numbers.stream()
                .map(number -> number * 2)
                .toList();
        System.out.println(list);
    }

    static void findLengthOfEachString(){
        List<String> words = List.of("java","stream");
        Map<Integer, List<String>> collect = words.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println(collect);
    }

    static void checkIfAnyNumberIsEven(){
        List<Integer> numbers = List.of(1,3,5,6);
        numbers.stream()
                .filter(number -> number % 2 == 0)
                .forEach(System.out::println);
    }

    static void checkIfAllNumbersArePositive(){
        List<Integer> numbers = List.of(1,2,3, -1);
        boolean b = numbers.stream()
                .allMatch(number -> number >0);
        System.out.println(b);
    }

    static void checkIfNoNumberIsNegative(){
        List<Integer> numbers = List.of(1,2,3);
        boolean b = numbers.stream()
                .noneMatch(number -> number < 0);
        System.out.println(b);
    }

    static void sortStringsAlphabetically(){
        List<String> names = List.of("Banana","Apple","Mango");
        names.stream()
                .sorted()
                .forEach(System.out::println);
    }

    static void sortNumbersDescending(){
        List<Integer> numbers = List.of(4,1,7,2);
        numbers.stream()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);
    }

    static void findMinimumNumber(){
        List<Integer> numbers = List.of(9,3,6);
        numbers.stream()
                .min(Comparator.naturalOrder())
                .ifPresent(System.out::println);
    }

    static void findFirstElement(){
        List<String> names = List.of("Java","Python","C++");
        names.stream()
                .findFirst()
                .ifPresent(System.out::println);
    }

    static void skipFirstTwoElements(){
        List<Integer> numbers = List.of(1,2,3,4,5);
        List<Integer> list = numbers.stream()
                .skip(2)
                .toList();
        System.out.println(list);
    }

    static void limitToFirstThreeElements(){
        List<Integer> numbers = List.of(10,20,30,40,50);
        List<Integer> list = numbers.stream()
                .limit(3)
                .toList();
        System.out.println(list);
    }

    static void removeDuplicateElements(){
        List<Integer> numbers = List.of(1,2,2,3,3,4);
        List<Integer> list = numbers.stream()
                .distinct()
                .toList();
        System.out.println(list);
    }

    static void convertIntegerListToStringList(){
        List<Integer> numbers = List.of(1,2,3);
        List<String> stringList=numbers.stream()
                .map(Objects::toString)
                .toList();
        System.out.println(stringList);
    }

    static void joinStringsWithComma(){
        List<String> words = List.of("A","B","C");
        String collect = words.stream()
                .collect(Collectors.joining(","));
        System.out.println(collect);
    }

    static void findSumOfAllNumbers(){
        List<Integer> numbers = List.of(1,2,3,4);
        Integer reduce = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println(reduce);
    }

    static void countTotalElements(){
        List<String> items = List.of("pen","pencil","eraser");
        long count = items.stream()
                .count();
        System.out.println(count);
    }

    static void checkIfListIsEmpty(){
        List<String> list = List.of();
        boolean checkElement= list.stream().findAny().isEmpty();
        System.out.println(checkElement);
    }

    static void convertListToSet(){
        List<String> names = List.of("A","B","A");
        Set<String> collect = names.stream()
                .collect(Collectors.toSet());
        System.out.println(collect);
    }
    }

