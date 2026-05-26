public class FullTimeEmployee extends Employee{
    private final double bonus;

    public FullTimeEmployee(String nameSurname, String duties, double salary, Department department, double bonus){
        super(nameSurname, duties, salary, department);
        this.bonus = bonus;
    }

    private double getBonus(){
        return bonus;
    }

    @Override
    public double salaryCalc(){
        return getSalary() + getBonus();
    }
}
