public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        System.out.println("Средняя з/п на пустом: " + book.calculateAverageSalary());

        for (int i = 1; i <= 11; i++) {
            boolean res = book.addEmployee("Сотрудник " + i, (i % 5) + 1, 50 + (i * 35));
            System.out.println("Добавлен " + i + ": " + res);
        }

        System.out.println("\n--- Итоговый список ---");
        book.printAllEmployees();

        System.out.println("\n--- Налоги ---");
        book.printTaxes("PROGRESSIVE");

        System.out.println("\n--- Поиск сотрудника с ID 5 ---");
        Employee e5 = book.getEmployeeById(5);
        System.out.println(e5 != null ? e5 : "Не найден");
    }
}

//coursework