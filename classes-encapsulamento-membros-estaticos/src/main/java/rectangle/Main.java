package rectangle;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter rectangle width and height: " );
        System.out.print("Widht: ");
        double w = sc.nextDouble();
        System.out.print("Height: ");
        double h = sc.nextDouble();
        Rectangle rectangle = new Rectangle( w, h);

        System.out.println(rectangle);


    }
}
