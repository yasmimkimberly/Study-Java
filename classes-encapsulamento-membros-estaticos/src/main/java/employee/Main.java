package employee;

import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Gross Salary: ");
        double grossSalary = sc.nextDouble();
        System.out.print("Tax: ");
        double tax = sc.nextDouble();
        Employee funcionario = new Employee(name, grossSalary, tax);

        System.out.println("Adicionar porcentagem de aumento? (s/n) ");
        sc.nextLine();
        double porcentagem;
        String yn = sc.nextLine();
        if(yn.equalsIgnoreCase("s")){
        System.out.print("Porcentagem: ");
            porcentagem = sc.nextDouble();
            funcionario.increaseSalary(porcentagem);
        }
            System.out.println(funcionario);



    }
}
