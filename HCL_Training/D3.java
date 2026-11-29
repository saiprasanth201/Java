//18 Nov

import java.util.*;
import java.util.stream.*;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {

        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class D3 {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );


        // 1. FILTER
        employees.stream()
                .filter(e -> e.salary > 40000)
                .forEach(System.out::println);


        // 2. MAP
        employees.stream()
                .map(e -> e.name.toUpperCase())
                .forEach(System.out::println);


        // 3. SORTED (DESCENDING)
        employees.stream()
                .sorted(Comparator.comparingDouble(
                    (Employee e) -> e.salary
                ).reversed())
                .forEach(System.out::println);


        // 4. DISTINCT
        employees.stream()
                .map(e -> e.department)
                .distinct()
                .forEach(System.out::println);


        // 5. PEEK
        employees.stream()
                .peek(e -> System.out.println(
                    "Processing name: " + e.name))
                .forEach(System.out::println);


        // 6. REDUCE (TOTAL SALARY)
        double totalSalary = employees.stream()
                .map(e -> e.salary)
                .reduce(0.0, (a, b) -> a + b);

        System.out.println("Total Salary: " + totalSalary);


        // 7. ALL MATCH
        boolean result = employees.stream()
                .allMatch(e -> e.salary > 6000);

        System.out.println("All Match: " + result);


        // 8. COUNT
        long employeeCount = employees.stream()
                .filter(e -> e.salary > 40000)
                .count();

        System.out.println("Count: " + employeeCount);


        // 9. ANY MATCH
        boolean anyMatch = employees.stream()
                .anyMatch(e -> e.salary > 60000);

        System.out.println("Any Match: " + anyMatch);


        // 10. ALL MATCH (FULL MATCH)
        boolean allMatch = employees.stream()
                .allMatch(e -> e.salary >= 30000);

        System.out.println("Full Match: " + allMatch);


        // 11. FIND ANY
        Optional<Employee> findAny = employees.stream()
                .filter(e -> e.department.equals("IT"))
                .findAny();

        System.out.println("Find Any: " + findAny);


        // 12. FIND FIRST
        Optional<Employee> findFirst = employees.stream()
                .filter(e -> e.salary > 40000)
                .findFirst();

        System.out.println("Find First: " + findFirst);


        // 13. NONE MATCH
        boolean noneMatch = employees.stream()
                .noneMatch(e -> e.department.equals("Sales"));

        System.out.println("None Match: " + noneMatch);


        // 14. PARTITIONING BY
        Map<Boolean, List<Employee>> partition =
                employees.stream()
                .collect(Collectors.partitioningBy(
                    e -> e.salary >= 50000
                ));

        System.out.println("\nPartitioning By:");
        System.out.println("Salary >= 50000: " + partition.get(true));
        System.out.println("Salary < 50000: " + partition.get(false));


        // 15. GROUPING BY
        Map<String, List<Employee>> grouping =
                employees.stream()
                .collect(Collectors.groupingBy(
                    e -> e.department
                ));

        System.out.println("\nGrouping By Department:");
        System.out.println(grouping);


        // 16. GROUPING BY WITH COUNTING
        Map<String, Long> count =
                employees.stream()
                .collect(Collectors.groupingBy(
                    e -> e.department,
                    Collectors.counting()
                ));

        System.out.println("\nDepartment Employee Count:");
        System.out.println(count);


        // 17. COLLECTORS.TOLIST
        List<String> names =
                employees.stream()
                .map(e -> e.name)
                .collect(Collectors.toList());

        System.out.println("\nEmployee Names:");
        System.out.println(names);


        // 18. COLLECTORS.JOINING
        String allNames =
                employees.stream()
                .map(e -> e.name)
                .collect(Collectors.joining(", "));

        System.out.println("\nJoined Names:");
        System.out.println(allNames);


        // 19. COLLECTORS.AVERAGINGDOUBLE
        double averageSalary =
                employees.stream()
                .collect(Collectors.averagingDouble(
                    e -> e.salary
                ));

        System.out.println("\nAverage Salary: " + averageSalary);


        // 20. COLLECTORS.COUNTING
        long totalEmployees =
                employees.stream()
                .collect(Collectors.counting());

        System.out.println("Total Employees: " + totalEmployees);


        // 21. NULL ARRAY HANDLING
        Employee[] nullArray = null;

        Stream<Employee> safeStream =
                nullArray == null
                ? Stream.empty()
                : Arrays.stream(nullArray);

        System.out.println("\nNull Array Count: " + safeStream.count());


        // 22. ARRAY TO STREAM
        Employee[] empArray = employees.toArray(new Employee[0]);

        System.out.println("\nArray Elements:");

        Arrays.stream(empArray)
                .forEach(System.out::println);

    }
}
