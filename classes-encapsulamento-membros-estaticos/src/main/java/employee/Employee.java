package employee;

public class Employee {
    private String name;
    private double grossSalary;
    private double tax;

    public Employee(String name, double grossSalary, double tax) {
        this.name = name;
        this.grossSalary = grossSalary;
        this.tax = tax;
    }

    public String getName() {
        return name;
    }

    public double getGrossSalary() {
        return grossSalary;
    }

    public double getTax() {
        return tax;
    }

    public void setName(String name) {
        this.name = name;
    }

   public double netSalary(){
        return grossSalary - tax;
   }


   public void  increaseSalary(double porcentagem ){
        grossSalary = ((porcentagem / 100) * grossSalary) + grossSalary;
    }

    @Override
    public String toString() {
        return "Employee: " + name + ",  $" + netSalary();
    }
}
