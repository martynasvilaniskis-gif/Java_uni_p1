public class Firm {

    private String name;
    private Department[] departments;

    public Firm() {
        departments = new Department[0];
    }

        /// Method to Add department
    public void addDepartment(Department department) {
        Department[] newDepartment = new Department [departments.length + 1];
        for (int i = 0; i < departments.length; i++) {
            newDepartment[i] = departments[i];
        }
        newDepartment[departments.length] = department;
        departments = newDepartment;
    }

        /// Method. Search for employee via name
    public Employee findEmployee(String nameSurname) {
        for (int i = 0; i < departments.length; i++) {
            if (departments[i] != null) {
                Employee[] employees = departments[i].getEmployees();

                for (int j = 0; j < employees.length; j++) {
                    if (employees[j] != null
                            && employees[j].getNameSurname() != null
                            && employees[j].getNameSurname().equals(nameSurname)) {
                        return employees[j];
                    }
                }
            }
        }
        return null;
    }

    public String getName() {
        return name;
    }
    public Department[] getDepartments() {
        return departments;
    }

    public void setName(String name) {
        this.name = name;
    }
}