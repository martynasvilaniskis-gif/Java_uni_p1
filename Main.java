public class Main {
    static void main(String[] args) {

        Firm firm1 = new Firm();
        firm1.setName("UAB Dycode");

        Department department1 = new Department();
        department1.setName("Apskaitos skyrius");
        Department department2 = new Department();
        department2.setName("Programavimo skyrius");
        Department department3 = new Department();
        department3.setName("Pardavimu skyrius");

        firm1.addDepartment(department1);
        firm1.addDepartment(department2);
        firm1.addDepartment(department3);


        HourlyEmployee employee1 = new HourlyEmployee("Jonas Jonaitis", "Apskaitininkas", 1600, department1);
        HourlyEmployee employee2 = new HourlyEmployee("Benas Bendorius", "Apskaitininkas", 1600, department1);
        FullTimeEmployee employee3 = new FullTimeEmployee("Linas Linaitis", "Programuotojas", 1500, department2, 400);
        FullTimeEmployee employee4 = new FullTimeEmployee("Ieva Yviene", "Programuotojas", 1800, department2, 600);
        FullTimeEmployee employee5 = new FullTimeEmployee("Kazys Kazlauskas", "Programuotojas", 1600, department2, 1000 );

        department1.addEmployee(employee1);
        department1.addEmployee(employee2);
        department2.addEmployee(employee3);
        department2.addEmployee(employee4);
        department2.addEmployee(employee5);

        // truksta metodo, kad skyriu bendras uzmokestis

        printFirm(firm1);

        Employee foundEmployee = firm1.findEmployee("Jonas Jonaitis");
        printFoundEmployee(foundEmployee);

        Employee[] allEmployees = getAllEmployees(firm1);

        sortEmployees(allEmployees);

        printSortedEmployees(allEmployees);
    }

    ///  Complete data print method
    public static void printFirm(Firm firm) {
        System.out.println("\n----- Company Info -----");
        System.out.println("Firm: " + firm.getName());

            for (int i = 0; i < firm.getDepartments().length; i++) {
                System.out.println("\nDepartment: " + firm.getDepartments()[i].getName());
                System.out.println("Number of employees: " + firm.getDepartments()[i].getNumberOfEmployees());

                    for (int j = 0; j < firm.getDepartments()[i].getEmployees().length; j++){
                        System.out.println("Employee: " + firm.getDepartments()[i].getEmployees()[j].getNameSurname()
                                + " | Duties: " + firm.getDepartments()[i].getEmployees()[j].getDuties()
                                + " | Final wage: " + firm.getDepartments()[i].getEmployees()[j].salaryCalc());
                    }
            }
    }

    ///  Print found employee and his department
    public static void printFoundEmployee(Employee employee) {
        System.out.println("\n----- Employee Search -----");

        if (employee != null) {
            System.out.println("Found Employee: " + employee.getNameSurname() + " | Department: " + employee.getDepartment().getName());
        } else {
            System.out.println("No Match Found.");
        }
    }

    /// puts all employees into an array
    public static Employee[] getAllEmployees(Firm firm) {
        int totalEmployees = 0;

        // check amount of employees in firm
        for (int i = 0; i < firm.getDepartments().length; i++) {
            totalEmployees += firm.getDepartments()[i].getNumberOfEmployees();
        }

        Employee[] allEmployees = new Employee[totalEmployees];
        int index = 0;

        // copy all employees into array
        for (int i = 0; i < firm.getDepartments().length; i++) {
            Employee[] departmentEmployees = firm.getDepartments()[i].getEmployees();

            for (int j = 0; j < departmentEmployees.length; j++) {
                if (departmentEmployees[j] != null) {
                    allEmployees[index] = departmentEmployees[j];
                    index++;
                }
            }
        }
        return allEmployees;
    }

    /// bubble sort employees from highest wage to lowest wage
    public static void sortEmployees(Employee[] employees) {
        for (int i = 0; i < employees.length - 1; i++) {
            for (int j = 0; j < employees.length - 1 - i; j++) {
                if (employees[j].salaryCalc() < employees[j + 1].salaryCalc()) {
                    Employee temp = employees[j];
                    employees[j] = employees[j + 1];
                    employees[j + 1] = temp;
                }
            }
        }
    }

    /// Print sorted employees
    public static void printSortedEmployees(Employee[] employees) {
        System.out.println("\n----- Employees Sorted By Wage -----");

        for (int i = 0; i < employees.length; i++) {
            System.out.println(
                    employees[i].getNameSurname()
                            + " | Duties: " + employees[i].getDuties()
                            + " | Department: " + employees[i].getDepartment().getName()
                            + " | Final wage: " + employees[i].salaryCalc()
            );
        }
    }
}

