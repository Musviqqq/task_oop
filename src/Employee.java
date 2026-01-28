public class Employee {
     String name;
     double salary;
     public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
     }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }

//        Tasks.filterEvenNumbers();
//        Tasks.convertStringsToUppercase();
//        Tasks.countGreaterThanTen();
//        Tasks.removeNullValues();
//        Tasks.findFirstStartingWithA();
//        Tasks.squareAndSortNumbers();
//        Tasks.sumOfEvenNumbers();
//        Tasks.convertListToMap();
//        Tasks.findMaximumValue();
//        Tasks.groupStringsByLength();
//        Tasks.partitionEvenAndOdd();
//        Tasks.findDuplicateElements();
//        Tasks.flattenListOfLists();
//        Tasks.sortEmployeesBySalary();
//        Tasks.findAverageSalary();
//        Tasks.printAllElements();
//        Tasks.filterNumbersGreaterThanFive();
//        Tasks.multiplyEachNumberByTwo();
//        Tasks.findLengthOfEachString();
//        Tasks.checkIfAnyNumberIsEven();
//        Tasks.checkIfAllNumbersArePositive();
//        Tasks.checkIfNoNumberIsNegative();
//        Tasks.sortStringsAlphabetically();
//        Tasks.sortNumbersDescending();
//        Tasks.findMinimumNumber();
//        Tasks.findFirstElement();
//        Tasks.skipFirstTwoElements();
//        Tasks.limitToFirstThreeElements();
//        Tasks.removeDuplicateElements();
//        Tasks.convertIntegerListToStringList();
//        Tasks.joinStringsWithComma();
//        Tasks.findSumOfAllNumbers();
//        Tasks.countTotalElements();
//        Tasks.checkIfListIsEmpty();
//        Tasks.convertListToSet();

}
