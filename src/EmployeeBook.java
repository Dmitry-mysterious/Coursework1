public class EmployeeBook {
    private final Employee[] employees = new Employee[10];

    // Средняя ЗП сотрудников
    public float calcAverageSalary() {
        int totalWage = 0;
        int countEmployee = 0;

        for (Employee employee : employees) {
            if (employee != null) {
                totalWage += employee.getWage();
                countEmployee++;
            } else break;

        }

        if (countEmployee == 0) return 0;

        return (float) totalWage / countEmployee;
    }

    // Вывод значения налогов
    public float outputTaxValues(int wage, String scheme) {
        float total = wage;

        switch (scheme.toUpperCase()) {
            case "PROPORTIONAL":
                total -= wage * 0.13f;
                break;

            case "PROGRESSIVE":
                if (wage <= 150) {
                    total -= wage * 0.13f;
                } else if (wage <= 350) {
                    total -= wage * 0.17f;
                } else {
                    total -= wage * 0.21f;
                }
                break;
        }

        return total;
    }

    // Индексирование ЗП по номеру отдела
    public void indexSalaries(int department, int percent) {

        for (Employee employee : employees) {
            if (employee == null || employee.getDepartment() != department) {
                continue;
            }

            float newSalary = employee.getWage() * (1 + percent / 100f);
            employee.setWage((int) newSalary);
        }
    }

    // Поиск сотрудника с ЗП больше указанной
    public void findFirstBySalary(int department, int wage) {

        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null || employees[i].getDepartment() != department) {
                continue;
            }

            if (employees[i].getWage() > wage) {
                System.out.println("Порядковый номер сотрудника: " + employees[i].getId());
                employees[i].printShortInfo();
                break;
            }
        }
    }

    // Поиск указанного кол-ва сотрудников с ЗП ниже указанной
    public void findFirstWithLowerSalary(int wage, int employeeNumber) {
        int found = 0;
        int i = 0;

        while (i < employees.length) {
            if (found == employeeNumber) {
                break;
            }

            if (employees[i] != null && employees[i].getWage() < wage) {
                System.out.println(employees[i]);
                found++;
            }

            i++;
        }
    }

    // Проверка, есть ли данный сотрудник по бухгалтерскому учету
    public boolean isValidEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee) && employee.getWage() != 0) {
                return true;
            }
        }
        return false;
    }

    // Метод добавления сотрудника в книгу сотрудников
    public boolean addInEmployeeBook(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    // Получение сотрудника по id
    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }


    // Переопределение метода
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (Employee employee : employees) {
            if (employee != null) {
                result.append(employee).append("\n");
            }
        }

        return result.toString();
    }
}
