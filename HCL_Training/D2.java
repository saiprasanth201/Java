//17 Nov

import java.util.*;
import java.util.function.*;

// Functional Interfaces
interface MyInterface {
    void display();
}

interface Add {
    int sum(int a, int b);
}

interface Check {
    boolean isEven(int n);
}

// Employee Class
class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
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

// Main Class
public class D2 {

    public static void main(String[] args) {

        // 1. Lambda without parameters
        MyInterface obj1 = () -> System.out.println("Hello Java");
        obj1.display();

        // 2. Lambda with one parameter
        Consumer<String> obj2 = name -> System.out.println("Hello " + name);
        obj2.accept("Sai");

        // 3. Addition
        Add obj3 = (a, b) -> a + b;
        System.out.println("Sum: " + obj3.sum(10, 20));

        // 4. Multiplication
        BiFunction<Integer, Integer, Integer> obj4 = (a, b) -> a * b;
        System.out.println("Multiplication: " + obj4.apply(5, 4));

        // 5. Even or Odd
        Check obj5 = n -> n % 2 == 0;
        System.out.println("Is Even: " + obj5.isEven(10));

        // 6. Square
        Function<Integer, Integer> obj6 = n -> n * n;
        System.out.println("Square: " + obj6.apply(5));

        // 7. Multiple statements
        BiFunction<Integer, Integer, Integer> obj7 = (a, b) -> {
            int sum = a + b;
            int product = a * b;
            System.out.println("Sum: " + sum);
            return product;
        };
        System.out.println("Product: " + obj7.apply(10, 5));

        // 8. ArrayList forEach
        ArrayList<Integer> list = new ArrayList<>(
            Arrays.asList(10, 20, 30, 40)
        );

        list.forEach(n -> System.out.println(n));

        // 9. Sorting
        ArrayList<Integer> numbers = new ArrayList<>(
            Arrays.asList(50, 10, 40, 20, 30)
        );

        numbers.sort((a, b) -> a - b);
        System.out.println("Sorted: " + numbers);

        // 10. Runnable
        Runnable r = () -> {
            for (int i = 1; i <= 5; i++) {
                System.out.println("Thread: " + i);
            }
        };

        Thread t = new Thread(r);
        t.start();

        // 11. Predicate
        Predicate<Integer> p = n -> n % 2 == 0;
        System.out.println("Predicate: " + p.test(10));

        // 12. Function
        Function<Integer, Integer> f = n -> n * n;
        System.out.println("Function: " + f.apply(6));

        // 13. Consumer
        Consumer<String> c = name -> System.out.println("Welcome " + name);
        c.accept("Sai");

        // 14. Supplier
        Supplier<Integer> s = () -> 100;
        System.out.println("Supplier: " + s.get());


        // EMPLOYEE STREAM OPERATIONS

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        System.out.println("\nEmployee Details:");

        employees.forEach(System.out::println);
    }
}
