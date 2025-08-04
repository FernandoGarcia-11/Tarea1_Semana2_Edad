import java.util.Scanner;

public class CalculadoraEdad {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingresa tu año de nacimiento: ");
        int nacimiento = entrada.nextInt();

        int edad = 2025 - nacimiento;

        System.out.println("Hola " + nombre + ", tu edad aproximada es: " + edad + " años.");
    }
}
