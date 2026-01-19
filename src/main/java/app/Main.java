package app;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO dao = new EmployeeDAO();

        dao.createTable();

        System.out.println("\n Додавання ");
        dao.addEmployee(new Employee("Oleg", 30, "Developer", 2000.0));
        dao.addEmployee(new Employee("Anna", 25, "HR", 1500.0));
        dao.addEmployee(new Employee("Ivan", 40, "Manager", 3000.0));

        System.out.println("\n Список всіх ");
        List<Employee> all = dao.getAllEmployees();
        for (Employee e : all) {
            System.out.println(e);
        }

        if (!all.isEmpty()) {
            int firstId = all.get(0).getId();
            System.out.println("\n Оновлення ID: " + firstId + " ");
            dao.updateEmployee(firstId, "Senior Developer", 4000.0);
        }

        System.out.println("\n Після оновлення ");
        for (Employee e : dao.getAllEmployees()) {
            System.out.println(e);
        }

        if (all.size() > 1) {
            int secondId = all.get(1).getId();
            System.out.println("\n Видалення ID: " + secondId);
            dao.deleteEmployee(secondId);
        }

        System.out.println("\n Фінальний список ");
        for (Employee e : dao.getAllEmployees()) {
            System.out.println(e);
        }
    }
}