public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    public boolean addEmployee(String name, int dept, int salary) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = new Employee(name, dept, salary);
                return true;
            }
        }
        return false;
    }

    public void printAllEmployees() {
        for (Employee e : employees) {
            if (e != null) {
                System.out.println(e.toString());
            }
        }
    }

    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee e : employees) {
            if (e == null) break;
            sum += e.getSalary();
            count++;
        }
        return count == 0 ? 0 : (double) sum / count;
    }

    public void printTaxes(String type) {
        for (Employee e : employees) {
            if (e == null) continue;
            double tax = 0;
            switch (type) {
                case "PROPORTIONAL":
                    tax = e.getSalary() * 0.13;
                    break;
                case "PROGRESSIVE":
                    int s = e.getSalary();
                    if (s <= 150) tax = s * 0.13;
                    else if (s <= 350) tax = s * 0.17;
                    else tax = s * 0.21;
                    break;
            }
            System.out.println("Налог (" + type + ") для " + e.getFullName() + ": " + tax);
        }
    }

    public void indexSalaryInDepartment(int dept, int percent) {
        for (Employee e : employees) {
            if (e == null || e.getDepartment() != dept) {
                continue;
            }
            int currentSalary = e.getSalary();
            e.setSalary(currentSalary + (currentSalary * percent / 100));
        }
    }

    public void findFirstHighWageInDept(int dept, int wage) {
        for (int i = 0; i < employees.length; i++) {
            Employee e = employees[i];
            if (e != null && e.getDepartment() == dept && e.getSalary() > wage) {
                System.out.print("№" + (i + 1) + " ");
                e.printShortInfo();
                break;
            }
        }
    }

    public void printEmployeesWithLowerWage(int wage, int employeeNumber) {
        int found = 0;
        int i = 0;
        while (i < employees.length) {
            Employee e = employees[i];
            if (e != null && e.getSalary() < wage) {
                e.printShortInfo();
                found++;
            }
            if (found == employeeNumber) break;
            i++;
        }
    }

    public boolean hasEmployeeBySalary(Employee target) {
        for (Employee e : employees) {
            if (e != null && e.equals(target)) return true;
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee e : employees) {
            if (e != null && e.getId() == id) return e;
        }
        return null;
    }
}

//coursework