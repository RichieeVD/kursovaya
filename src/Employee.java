import java.util.Objects;

public class Employee {
    private final String fullName; // Ф.И.О. — String
    private int department;        // Отдел — int
    private int salary;            // Зарплата — int
    private final int id;          // id — int
    private static int idCounter = 1;

    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        this.id = idCounter++;
    }

    public String getFullName() { return fullName; }
    public int getDepartment() { return department; }
    public int getSalary() { return salary; }
    public int getId() { return id; }

    public void setDepartment(int department) { this.department = department; }
    public void setSalary(int salary) { this.salary = salary; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public int hashCode() {
        return Objects.hash(salary);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", ФИО: " + fullName + ", Отдел: " + department + ", Зарплата: " + salary;
    }

    public void printShortInfo() {
        System.out.println("Сотрудник: " + fullName + ", Зарплата: " + salary);
    }
}

//coursework