import java.lang.reflect.Array;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        EmployeeBook employeeBook = new EmployeeBook();

        employeeBook.addEmployee("Д.В.Сивухин", 1, 450000);
        employeeBook.addEmployee("Н.М.Карпушина", 1, 50000);
        employeeBook.addEmployee("О.В.Храбрый", 2, 250000);
        employeeBook.addEmployee("А.В. Денисов", 2, 200000);
        employeeBook.addEmployee("А.П.Прохоров", 3, 230000);
        employeeBook.addEmployee("В.Ю.Николенко", 3, 180000);
        employeeBook.addEmployee("М.М.Делягин", 4, 350000);
        employeeBook.addEmployee("Н.Н.Стариков", 4, 370000);
        employeeBook.addEmployee("А.А.Фурсов", 5, 300000);
        employeeBook.addEmployee("Б.Г.Зайцев", 5, 280000);
        Employee targetEmployee = new Employee("Б.Г.Зайцев", 5, 100000);

        System.out.println("информация о сотрудниках, полная и короткая");
        employeeBook.printList();
        System.out.println("средняя зарплата");
        System.out.println(employeeBook.averageSalary());
        System.out.println("расчет НДФЛ по различным схемам");
        employeeBook.tax("PROPORTIONAL");
        employeeBook.tax("PROGRESSIVE");
        System.out.println("увеличить зарплату следующих сотрудников:");
        employeeBook.increaseSalary(1, 10);
        System.out.println("первый сотрудник в указанном отделе с зарплатой выше указанной");
        employeeBook.findEmployeeHighSalary(4, 360000);
        System.out.println("сотрудники с зарплатой ниже заданной:");
        employeeBook.findEmployeeLowSalary(210000, 10);
        System.out.println("проверка наличия сотрудника по зарплате");
        System.out.println(employeeBook.findEmployee(targetEmployee));
        System.out.println("поиск по Id");
        System.out.println(employeeBook.findById(2));


    }
}
