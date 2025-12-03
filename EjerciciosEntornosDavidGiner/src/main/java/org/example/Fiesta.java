package org.example;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Fiesta {

    static void main() {
        Scanner entrada = new Scanner(System.in);

        int num;

        while(true) {
            try {
                System.out.println("Cuanta gente Tinín no conoce en la fiesta?");
                num = entrada.nextInt();
                break;
            }catch(InputMismatchException e) {
                System.out.println("ERROR: El programa no admite texto");
                entrada.nextLine();
            }
        }

        entrada.nextLine();

        for (int i = 0; i < num; i++) {

            String nombre = entrada.nextLine();

            String[] vector = nombre.split(" ");

            if (vector[0].equals("Soy")) {

                System.out.println("Hola, " + vector[1]);
            }else{
                System.out.println("No encaja con el formato, vuelve a escribir.");
                i--;
            }
        }

    }
}
