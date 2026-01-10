import java.text.DecimalFormat;

public class EmployeeBook {
    private Employee[] list = new Employee[10];

    public void printList() {
        for (Employee employee : list) {
            if (employee != null) {
                System.out.println(employee);
                employee.printShortInfo();
            }
        }
    }

    public float averageSalary() {
        float sum = 0;
        int count = 0;
        for (Employee employee : list) {
            if (employee != null) {
                sum += employee.getSalary();
                count++;
            }
        }
        return sum / count;
    }

    public void tax(String taxType) {
        System.out.println("Расчет НДФЛ по схеме " + taxType);
        for (Employee employee : list) {
            if (employee != null) {
                double tax = countTax(employee, taxType);
                System.out.println("сотрудник: " + employee.getName() + ", зарплата: " + employee.getSalary() + ", НДФЛ: " + tax);
            }
        }
    }

    public float countTax(Employee employee, String taxType) {
        switch (taxType.toUpperCase()) {
            case "PROPORTIONAL":
                return (float) (employee.getSalary() * 0.13);
            case "PROGRESSIVE":
                double salary = employee.getSalary();
                if (salary <= 150000) {
                    return (float) (salary * 0.13);
                } else if (salary <= 350000) {
                    return (float) (salary * 0.17);
                } else {
                    return (float) (salary * 0.21);
                }
            default:
                System.out.println("укажите тип налога");
                return 0;
        }
    }

    public void increaseSalary(int department, int percent) {
        for (Employee employee : list) {
            if (employee != null && employee.getDepartment() == department) {
                employee.setSalary(Math.round(employee.getSalary() * (percent / 100f + 1)));
                System.out.printf("отдел: %d, сотрудник: %s, новая зарплата: %.2f%n", employee.getDepartment(), employee.getName(), employee.getSalary());
            }
        }
    }

    public void findEmployeeHighSalary(int department, double minSalary) {
        for (int i = 0; i < list.length; i++) {
            Employee employee = list[i];
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > minSalary) {
                System.out.println("сотрудник " + (i + 1));
                employee.printShortInfo();
                break;
            }
        }
    }

    public void findEmployeeLowSalary(double wage, int quantityEmployees) {
        int count = 0;
        int i = 0;
        while (i < list.length && count < quantityEmployees) {
            Employee employee = list[i];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }
            i++;
            if (count == quantityEmployees) {
                break;
            }
        }
        if (count == 0) {
            System.out.println("нет сотрудников по заданным критериям");
        }

    }

    public boolean findEmployee(Employee targetEmployee) {
        for (Employee employee : list) {
            if (employee != null && employee.equals(targetEmployee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(String name, int department, double salary) {
        int i = findPosition();
        if (i == -1) {
            System.out.println("нет вакансий");
            return false;
        }
        list[i] = new Employee(name, department, salary);
        return true;
    }

    private int findPosition() {
        for (int i = 0; i < list.length; i++) {
            if (list[i] == null) {
                return i;
            }
        }
        return -1;
    }

    public Employee findById(int id) {
        for (Employee employee : list) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }
}

