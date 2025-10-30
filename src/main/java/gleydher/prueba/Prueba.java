
package gleydher.prueba;

import java.util.Scanner;

public class Prueba {
    
 public static void main (String [] args) {
     
     Scanner Scanner = new Scanner(System.in);
     
// definición de cada una de las variables
int a = 0, b = 0, c = 0, d = 0, e = 0;
    boolean condition = true;
// --- SOLICITAR VALORES AL USUARIO USANDO SCANNER ---

//YO SOY  EL MEJOR
        
        System.out.println("--- INGRESO DE VALORES ---");
        System.out.print("Ingrese el valor inicial para 'a': ");
        a = Scanner.nextInt(); 
        System.out.print("Ingrese el valor inicial para 'b': ");
        b = Scanner.nextInt();
        System.out.print("Ingrese el valor inicial para 'd': ");
        d = Scanner.nextInt();
        System.out.print("Ingrese el valor inicial para 'e': ");
        e = Scanner.nextInt();
        
        Scanner.close(); 
        
        System.out.println("\n--- RESULTADO DE LAS OPERACIONES ---");
        System.out.println("Valores iniciales: a=" + a + ", b=" + b + ", d=" + d + ", e=" + e + "\n");
        
        // Operador de pre-incremento (++a)
        // Primero incrementa 'a' (a pasa a ser a+1), luego asigna a 'c'
        c = ++a - ++b ;
        System.out.println("Operador Pre-incremento (++a):");
        System.out.println("  El valor de c es: " + c);
        System.out.println("  El nuevo valor de a es: " + a);
        System.out.println();

        // Operador de post-incremento (b++)
        // Primero asigna el valor original de 'b' a 'c', luego incrementa 'b' (b pasa a ser b+1)
        c = b++ * ++a;
        System.out.println("Operador Post-incremento (b++):");
        System.out.println("  El valor de c es: " + c);
        System.out.println("  El nuevo valor de b es: " + b);
        System.out.println();
        
        // Operador de pre-decremento (--d)
        // Primero decrementa 'd' (d pasa a ser d-1), luego asigna a 'c'
        c = --d + --e;
        System.out.println("Operador Pre-decremento (--d):");
        System.out.println("  El valor de c es: " + c);
        System.out.println("  El nuevo valor de d es: " + d);
        System.out.println();

        // Operador de post-decremento (e--)
        // Primero asigna el valor original de 'e' a 'c', luego decrementa 'e' (e pasa a ser e-1)
        c = e-- / --d;
        System.out.println("Operador Post-decremento (e--):");
        System.out.println("  El valor de c es: " + c);
        System.out.println("  El nuevo valor de e es: " + e);
        System.out.println();
        

    }
}
