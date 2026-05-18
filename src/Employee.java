public class Employee {
    private final String lastName;
    private final String firstName;
    private final String middleName;
    private int department;
    private int wage;
    private static int counter = 1;
    private final int id;


    // Конструктор
    public Employee(String lastName, String firstName, String middleName, int department, int wage) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.department = department;
        this.wage = wage;
        this.id = counter;
        counter++;
    }

    // Геттеры
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getMiddleName() { return middleName; }
    public int getDepartment() { return department; }
    public int getWage() { return wage; }
    public int getId() { return id; }

    // Сеттеры
    public void setDepartment(int department) {
        this.department = department;
    }

    public void setWage(int wage) {
        this.wage = wage;
    }

    // Методы
    public void printShortInfo() {
        System.out.println("Имя сотрудника: " + firstName + ". Зарплата: " + wage);
    }

    // Переопределение методов
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Employee employee = (Employee) o;

        return wage == employee.wage;
    }

    @Override
    public String toString() {
        return "Имя сотрудника: " + firstName
                + ", фамилия: " + lastName
                + ", отчетсво: " + middleName
                + ". Отдел: " + department
                + ", зарплата: " + wage
                + ", id: " + id;
    }
}
