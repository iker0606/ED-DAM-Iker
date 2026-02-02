package packagePrueba;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class EjercicioExamen {

    public static void main(String[] args) throws NumberFormatException, IOException {

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        char opcion;

        do {

            System.out.println("====== MENÚ PRINCIPAL ======");
            System.out.println("a / A - Números amigos");
            System.out.println("l / L - Lista de números primos");
            System.out.println("s / S - Salir");
            System.out.println("============================");
            System.out.print("Elige una opción: ");

            opcion = teclado.readLine().charAt(0);  

            switch (opcion) {

                case 'a':
                case 'A':
                	System.out.println();
                    System.out.print("Introduce el primer número: ");
                    int n1 = Integer.parseInt(teclado.readLine());

                    System.out.print("Introduce el segundo número: ");
                    int n2 = Integer.parseInt(teclado.readLine());

                    if (sonAmigos(n1, n2)) {
                    	System.out.println();
                        System.out.println(n1 + " y " + n2 + " SON números amigos.");
                    } else {
                    	System.out.println();
                        System.out.println(n1 + " y " + n2 + " NO son números amigos.");
                    }
                    
                    System.out.println();
                    System.out.println("Pulsa ENTER para volver al menú...");
                    teclado.readLine(); 
                    break;

                case 'l':
                case 'L':
                	System.out.println();
                    System.out.print("Introduce un número: ");
                    int limite = Integer.parseInt(teclado.readLine());
                    
                    System.out.println();
                    System.out.println("Números primos hasta " + limite + ":");
                    for (int i = 2; i <= limite; i++) {
                        if (esPrimo(i)) {
                            System.out.print(i + " ");
                        }
                    }
                    System.out.println();
                    System.out.println();
                    System.out.println("Pulsa ENTER para volver al menú...");
                    teclado.readLine(); 
                    break;

                case 's':
                case 'S':
                	System.out.println();
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                	System.out.println();
                    System.out.println("Opción incorrecta. Inténtalo de nuevo.");
                    System.out.println();
            }

        } while (opcion != 's' && opcion != 'S');

    }

    public static boolean sonAmigos(int a, int b) {
    	 int suma1 = 0;
         for (int i = 1; i <= a / 2; i++) {
             if (a % i == 0) {
            	 suma1 += i;
             }
         }
         int suma2 = 0;
         for (int x = 1; x <= b / 2; x++) {
             if (b % x == 0) {
            	 suma2 += x;
             }
         }
        return suma1 == b && suma2 == a;
    }

    public static boolean esPrimo(int n) {
        if (n < 2) {
        	return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
            	return false;
            }
        }
        return true;
    }
}

