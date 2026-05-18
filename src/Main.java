void main(String[] args) {
    Employee emp1 = new Employee("Рябов", "Андрей", "Анатольевич", 1, 100);
    Employee emp2 = new Employee("Иванов", "Иван", "Иванович", 2, 150);
    Employee emp3 = new Employee("Петров", "Пётр", "Петрович", 2, 120);
    Employee emp4 = new Employee("Сидоров", "Сидор", "Сидорович", 3, 200);
    Employee emp5 = new Employee("Кузнецова", "Анна", "Владимировна", 4, 280);
    Employee emp6 = new Employee("Соколов", "Алексей", "Андреевич", 5, 350);
    Employee emp7 = new Employee("Михайлова", "Екатерина", "Дмитриевна", 1, 400);
    Employee emp8 = new Employee("Фёдоров", "Павел", "Николаевич", 2, 80);
    Employee emp9 = new Employee("Морозова", "Ольга", "Викторовна", 3, 180);
    Employee emp10 = new Employee("Волков", "Артём", "Александрович", 4, 300);
    Employee emp11 = new Employee("Новикова", "Татьяна", "Юрьевна", 5, 450);

    System.out.println("--|| ВСЕ МЕТОДЫ EMPLOYEE ||--");

    System.out.println("emp1.getLastName() = " + emp1.getLastName());
    System.out.println("emp1.getFirstName() = " + emp1.getFirstName());
    System.out.println("emp1.getMiddleName() = " + emp1.getMiddleName());
    System.out.println("emp1.getDepartment() = " + emp1.getDepartment());
    System.out.println("emp1.getWage() = " + emp1.getWage());
    System.out.println("emp1.getId() = " + emp1.getId());

    emp8.setDepartment(1);
    System.out.println("emp8.getDepartment() = " + emp8.getDepartment());

    emp1.setWage(80);
    System.out.println("emp1.getWage() = " + emp1.getWage());

    emp11.printShortInfo();

    System.out.println("emp1.equals(emp8) = " + emp1.equals(emp8));

    System.out.println(emp10);

    System.out.println();


    System.out.println("--|| ВСЕ МЕТОДЫ EMPLOYEE BOOK ||--");

    EmployeeBook employeeBook = new EmployeeBook();

    employeeBook.addInEmployeeBook(emp1);
    employeeBook.addInEmployeeBook(emp2);
    employeeBook.addInEmployeeBook(emp3);
    employeeBook.addInEmployeeBook(emp4);
    employeeBook.addInEmployeeBook(emp5);
    employeeBook.addInEmployeeBook(emp6);
    employeeBook.addInEmployeeBook(emp7);
    employeeBook.addInEmployeeBook(emp8);
    employeeBook.addInEmployeeBook(emp9);
    System.out.println("employeeBook.addInEmployeeBook(emp10) = " + employeeBook.addInEmployeeBook(emp10));
    System.out.println("employeeBook.addInEmployeeBook(emp11) = " + employeeBook.addInEmployeeBook(emp11));

    System.out.println("employeeBook.calcAverageSalary() = " + employeeBook.calcAverageSalary());

    System.out.println("employeeBook.outputTaxValues(350, \"Proportional\") = " + employeeBook.outputTaxValues(350, "Proportional"));
    System.out.println("employeeBook.outputTaxValues(350, \"progressive\") = " + employeeBook.outputTaxValues(350, "progressive"));

    employeeBook.indexSalaries(2, 10);

    System.out.println();

    System.out.println(employeeBook);

    employeeBook.findFirstBySalary(4, 200);

    System.out.println();

    employeeBook.findFirstWithLowerSalary(200, 3);

    System.out.println();

    System.out.println("employeeBook.isValidEmployee(emp11) = " + employeeBook.isValidEmployee(emp11));

    System.out.println();

    System.out.println("employeeBook.getEmployeeById(3) = " + employeeBook.getEmployeeById(8));

}
