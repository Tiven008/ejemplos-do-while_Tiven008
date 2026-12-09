/*
 Este programa genera el resultado de
 4 elevado a la potencia 3

 Donde número = 4 y potencia = 3

 Agregar los cambios necesarios para que tanto número y potencia 
 sean ingresados por teclado por el usuario.

 La pontencia ingresada siempre debe ser menor al numero; caso contrariom numero
 vale 4 y la potencia vale 3
 */
package ejemplos02;
/**
 *
 * @author reroes
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejemplo05 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        // 2. numero, i[0, n]
        int numero;
        // 3. potencia, i[0, n]
        int potencia;
        // 6. resultado, i[0, n]
        int resultado;

        int contador;
        
        resultado = 1;
        contador = 1;
        System.out.println("Ingrese el numero");
        numero = entrada.nextInt();
        System.out.println("Ingrese la potencia del numero");
        potencia = entrada.nextInt();   
        
        if (potencia >= numero) {
            numero = 4;
            potencia = 3;
        }

        do {
            resultado = resultado * numero;
            contador = contador + 1;
        } while (contador <= potencia);

        System.out.printf("%d elevado a la potencia %d es %d\n",
                numero, potencia, resultado);
    }
}
