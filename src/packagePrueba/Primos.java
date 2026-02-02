package packagePrueba;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Primos {
    
    public static void main(String[] args) throws NumberFormatException, IOException {

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        
        int num = Integer.parseInt(teclado.readLine());
        boolean esPrimo = true;

        if (num <= 1) {
            esPrimo = false;
        } else {
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
        }

        if (esPrimo) {
            System.out.println(num + " SÍ es primo.");
        } else {
            System.out.println(num + " NO es primo.");
        }
    }
}
