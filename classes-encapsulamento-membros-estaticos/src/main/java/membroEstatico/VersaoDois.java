package membroEstatico;
import java.util.Locale;
import java.util.Scanner;

public class VersaoDois {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            // Instanciou a classe Calculator
            Calculator calc = new Calculator();
            System.out.print("Enter radius: ");
            double radius = sc.nextDouble();
            double c = calc.circumference(radius);
            double v = calc.volume(radius);
            System.out.printf("Circumference: %.2f%n", c);
            System.out.printf("Volume: %.2f%n", v);
            System.out.printf("PI value: %.2f%n", calc.PI);
        }
    }

