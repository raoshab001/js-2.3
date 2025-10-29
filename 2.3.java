import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Comparator;

// ============================
// PART A: Sorting Employee Objects Using Lambda Expressions
// ============================
class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

class EmployeeSorting {
    public static void runEmployeeSorting() {
        System.out.println("\n=== PART A: SORTING EMPLOYEES USING LAMBDA EXPRESSIONS ===");

        List<Employee> employees = Arrays.asList(
            new Employee("Ayush", 25, 45000),
            new Employee("Priya", 30, 55000),
            new Employee("Ravi", 22, 40000),
            new Employee("Sneha", 28, 50000)
        );

        System.out.println("\nOriginal List:");
        employees.forEach(System.out::println);

        // Sort by name (alphabetically)
        employees.sort((e1, e2) -> e1.name.compareToIgnoreCase(e2.name));
        System.out.println("\nSorted by Name:");
        employees.forEach(System.out::println);

        // Sort by age (ascending)
        employees.sort(Comparator.comparingInt(e -> e.age));
        System.out.println("\nSorted by Age (Ascending):");
        employees.forEach(System.out::println);

        // Sort by salary (descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("\nSorted by Salary (Descending):");
        employees.forEach(System.out::println);
    }
}

// ============================
// PART B: Filtering and Sorting Students Using Streams
// ============================
class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + "%)";
    }
}

class StudentFiltering {
    public static void runStudentFiltering() {
        System.out.println("\n=== PART B: FILTERING AND SORTING STUDENTS USING STREAMS ===");

        List<Student> students = Arrays.asList(
            new Student("Ayush", 82.5),
            new Student("Ravi", 68.0),
            new Student("Sneha", 90.2),
            new Student("Priya", 76.3),
            new Student("Amit", 55.4)
        );

        System.out.println("\nOriginal Student List:");
        students.forEach(System.out::println);

        System.out.println("\nStudents scoring above 75%, sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name + " (" + s.marks + "%)")
                .forEach(System.out::println);
    }
}

// ============================
// PART C: Stream Operations on Product Dataset
// ============================
class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return name + " | " + category + " | ₹" + price;
    }
}

class ProductStreamOperations {
    public static void runProductStreamOps() {
        System.out.println("\n=== PART C: STREAM OPERATIONS ON PRODUCT DATASET ===");

        List<Product> products = Arrays.asList(
            new Product("Laptop", 75000, "Electronics"),
            new Product("Mouse", 800, "Electronics"),
            new Product("Keyboard", 1200, "Electronics"),
            new Product("Chair", 3500, "Furniture"),
            new Product("Table", 7000, "Furniture"),
            new Product("Pen", 20, "Stationery"),
            new Product("Notebook", 50, "Stationery")
        );

        System.out.println("\nProduct List:");
        products.forEach(System.out::println);

        // Group products by category
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));

        System.out.println("\nGrouped by Category:");
        grouped.forEach((cat, list) -> {
            System.out.println(cat + " -> " + list.stream()
                    .map(p -> p.name)
                    .collect(Collectors.joining(", ")));
        });

        // Find most expensive product per category
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));

        System.out.println("\nMost Expensive Product per Category:");
        maxByCategory.forEach((cat, prod) ->
                System.out.println(cat + " -> " + prod.get().name + " (₹" + prod.get().price + ")"));

        // Calculate average price
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));

        System.out.println("\nAverage Price of All Products: ₹" + String.format("%.2f", avgPrice));
    }
}

// ============================
// MAIN CLASS – To Run All Parts
// ============================
public class LambdaAndStreamDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n========= JAVA LAMBDA & STREAM PROJECT =========");
            System.out.println("1. Sort Employees (Lambda)");
            System.out.println("2. Filter & Sort Students (Streams)");
            System.out.println("3. Product Stream Operations (Group, Max, Avg)");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    EmployeeSorting.runEmployeeSorting();
                    break;
                case 2:
                    StudentFiltering.runStudentFiltering();
                    break;
                case 3:
                    ProductStreamOperations.runProductStreamOps();
                    break;
                case 4:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
