public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    // Добавление нового сотрудника
    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false; // Нет свободного места
    }

    // Получение сотрудника по ID
    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    // Вывод всех сотрудников
    public void printAllEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    // Среднее значение зарплат
    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee employee : employees) {
            if (employee != null) {
                sum += employee.getSalary();
                count++;
            }
        }
        return count > 0 ? (double) sum / count : 0;
    }

    // Расчет налогов
    public void calculateTaxes(String taxType) {
        for (Employee employee : employees) {
            if (employee != null) {
                int salary = employee.getSalary();
                double tax = 0;

                switch (taxType) {
                    case "PROPORTIONAL":
                        tax = salary * 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (salary <= 150) {
                            tax = salary * 0.13;
                        } else if (salary <= 350) {
                            tax = salary * 0.17;
                        } else {
                            tax = salary * 0.21;
                        }
                        break;
                }
                System.out.println("Сотрудник " + employee.getFullName() +
                        ", зарплата: " + salary +
                        ", налог: " + tax);
            }
        }
    }

    // Индексация зарплат в отделе
    public void indexSalaries(int department, double percent) {
        for (Employee employee : employees) {
            if (employee == null) continue;
            if (employee.getDepartment() != department) continue;

            int newSalary = (int) (employee.getSalary() * (1 + percent / 100));
            employee.setSalary(newSalary);
        }
    }

    // Поиск первого сотрудника в отделе с зарплатой > wage
    public void findEmployeeByDepartmentAndWage(int department, int wage) {
        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee == null) continue;
            if (employee.getDepartment() == department && employee.getSalary() > wage) {
                System.out.println("Найден сотрудник на позиции " + (i + 1) + ":");
                employee.printShortInfo();
                break;
            }
        }
    }

    // Вывести первых N сотрудников с зарплатой < wage
    public void printEmployeesWithSalaryLessThan(int wage, int employeeNumber) {
        int count = 0;
        int index = 0;
        while (index < employees.length && count < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }
            index++;
        }
    }

    // Проверка наличия сотрудника (по зарплате)
    public boolean containsEmployee(Employee target) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(target)) {
                return true;
            }
        }
        return false;
    }
}
