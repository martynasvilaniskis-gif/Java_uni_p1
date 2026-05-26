public class HourlyEmployee extends Employee{

    public HourlyEmployee(String nameSurname, String duties, double salary, Department department){
        super(nameSurname, duties, salary, department);
    }

    @Override
    public double salaryCalc(){
        return getSalary();
    }
}
