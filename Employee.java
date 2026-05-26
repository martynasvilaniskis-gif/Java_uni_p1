public abstract class Employee {

    private final String nameSurname;
    private final String duties;
    private final double salary;
    private final Department department;

    public Employee(String nameSurname, String duties, double salary, Department department) {
        this.nameSurname = nameSurname;
        this.duties = duties;
        this.salary = salary;
        this.department = department;
    }

    public abstract double salaryCalc();

    public String getNameSurname() {
        return nameSurname;
    }
    public String getDuties() {
        return duties;
    }
    public double getSalary() {
        return salary;
    }
    public Department getDepartment() {
        return department;
    }
}