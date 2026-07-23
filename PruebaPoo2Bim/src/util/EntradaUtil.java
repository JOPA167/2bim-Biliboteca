package util;

import java.util.Scanner;

// principio SRP (Single Responsibility)
public class EntradaUtil {

    private static final Scanner SCANNER = new Scanner(System.in);

    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return SCANNER.nextLine().trim();
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Numero invalido,por favor ingrese un número válido.");
            }
        }
    }
}
