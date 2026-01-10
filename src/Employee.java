import java.util.Objects;

public class Employee {
    private String name;
    private int department;
    private double salary;
    private static int idNext = 1;
    private int id;

    public Employee(String name, int department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
        this.id = idNext++;
    }

    public String getName() {
        return this.name;
    }

    public int getDepartment() {
        return this.department;
    }

    public double getSalary() {
        return this.salary;
    }

    public int getId() {
        return this.id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return Objects.equals(salary, employee.salary);
    }

    @Override
    public String toString() {
        return id + " Ф.И.О.: " + this.name + ", Отдел №" + this.department + ", Зарплата: " + this.salary;
    }

    public void printShortInfo() {
        System.out.println(" Ф.И.О.: " + name + ", Зарплата: " + salary);
    }
}
