public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // Добавляем сотрудников (11-й не добавится)
        System.out.println("=== Добавление сотрудников ===");
        System.out.println(book.addEmployee(new Employee("Иванов И.И.", 1, 100))); // true
        System.out.println(book.addEmployee(new Employee("Петров П.П.", 2, 200))); // true
        System.out.println(book.addEmployee(new Employee("Сидоров С.С.", 1, 300))); // true
        System.out.println(book.addEmployee(new Employee("Козлов К.К.", 3, 400))); // true
        System.out.println(book.addEmployee(new Employee("Волков В.В.", 2, 120))); // true
        System.out.println(book.addEmployee(new Employee("Зайцев З.З.", 1, 250))); // true
        System.out.println(book.addEmployee(new Employee("Медведев М.М.", 4, 320))); // true
        System.out.println(book.addEmployee(new Employee("Лисицын Л.Л.", 5, 180))); // true
        System.out.println(book.addEmployee(new Employee("Бобров Б.Б.", 3, 140))); // true
        System.out.println(book.addEmployee(new Employee("Соколов С.С.", 2, 380))); // true
        System.out.println(book.addEmployee(new Employee("Орлов О.О.", 1, 90)));  // false — переполнение

        System.out.println("\n=== Список всех сотрудников ===");
        book.printAllEmployees();

        System.out.println("\n=== Средняя зарплата ===");
        System.out.println("Средняя зарплата: " + String.format("%.2f", book.calculateAverageSalary()));

        System.out.println("\n=== Налоги (PROPORTIONAL) ===");
        book.calculateTaxes("PROPORTIONAL");

        System.out.println("\n=== Налоги (PROGRESSIVE) ===");
        book.calculateTaxes("PROGRESSIVE");

        System.out.println("\n=== Индексация зарплат (отдел 1, +10%) ===");
        book.indexSalaries(1, 10);
        book.printAllEmployees();

        System.out.println("\n=== Поиск сотрудника в отделе 2 с зарплатой > 150 ===");
        book.findEmployeeByDepartmentAndWage(2, 150);

        System.out.println("\n=== Первые 3 сотрудника с зарплатой < 200 ===");
        book.printEmployeesWithSalaryLessThan(200, 3);

        System.out.println("\n=== Проверка наличия сотрудника по зарплате ===");
        Employee sample = new Employee("Тест Т.Т.", 9, 200); // зарплата 200
        System.out.println("Сотрудник с зарплатой 200 найден: " + book.containsEmployee(sample));

        Employee notFound = new Employee("Нет Н.Н.", 9, 999);
        System.out.println("Сотрудник с зарплатой 999 найден: " + book.containsEmployee(notFound));

        System.out.println("\n=== Получение сотрудника по ID ===");
        Employee found = book.getEmployeeById(3);
        if (found != null) {
            System.out.println("Найден: " + found);
        } else {
            System.out.println("Сотрудник с таким ID не найден.");
        }

        Employee notFoundById = book.getEmployeeById(99);
        if (notFoundById != null) {
            System.out.println("Найден: " + notFoundById);
        } else {
            System.out.println("Сотрудник с ID 99 не найден.");
        }
    }
}
