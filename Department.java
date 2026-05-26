public class Department {
    private String name;
    private Employee[] employees;

    public Department() { employees = new Employee[0]; }

    public String getName() { return name; }
    public Employee[] getEmployees() { return employees; }

    public void setName(String name) { this.name = name; }

        /// Method. Return number of employees
        public int getNumberOfEmployees() {
            int count = 0;

            for (Employee employee : employees) {
                if (employee != null) {
                    count++;
                }
            }

            return count;
        }

        /// Method. Add employee
    public void addEmployee(Employee employee) {
        Employee[] newEmployee = new Employee [employees.length + 1];
        for (int i = 0; i < employees.length; i++) {
            newEmployee[i] = employees[i];
        }
        newEmployee[employees.length] = employee;
        employees = newEmployee;
    }
}
