package app;

public class Employee {
    private int id;
    private String name;
    private int age;
    private String position;
    private double salary;

    public Employee(String name, int age, String position, double salary) {
        this.name = name;
        this.age = age;
        this.position = position;
        this.salary = salary;
    }

    public Employee() {}


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; } // <--- Додано

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; } // <--- Додано

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; } // <--- Додано

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; } // <--- Додано

    @Override
    public String toString() {
        return "Employee{id=" + id + ", name='" + name + "', age=" + age +
                ", position='" + position + "', salary=" + salary + "}";
    }
}