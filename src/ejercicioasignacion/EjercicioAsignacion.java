package ejercicioasignacion;

import java.util.Scanner;

public class EjercicioAsignacion {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        //asignación de variables
        System.out.println("Ingrese el valor de su primera variable");
        int a = teclado.nextInt();
        System.out.println("Ingrese el valor de su segunda variable");
        int b = teclado.nextInt();
        System.out.println("Ingrese el valor de su tercera variable");
        int c = teclado.nextInt();
        System.out.println("Ingrese el valor de su cuarta variable");
        int d = teclado.nextInt();
        
        //Declaracion de operaciones.
        int suma;
        int resta;
        int division;
        int multiplicacion;

        a = ++a; //pre-incremento
        b = b++; //post-incremento
        c = --c;//pre-decremento
        d = d--;//post-decremento
        //hola
        //Operaciones
        suma = a + b;
        resta = a - b;
        division = d / c; 
        multiplicacion = b * a;
        
        
        //Mostrar por consola
        System.out.println("el valor de tu primera variable es: " + a + 
                " su variable incremento un 1");
        System.out.println("el valor de tu segunda variable es: " + b + 
                " su variable incrementa un 1 despues de ser operada");
        System.out.println("el valor de tu tercera variable es: " + c + 
                " su variable decrementa un 1");
        System.out.println("el valor de tu  cuarta variable es: " + d + 
                " su variable decrementa un 1 despues de ser operada" );
        
        //Mostrar por consola operaciones.
        System.out.println("El resultado de la suma es: "+ suma);
        System.out.println("El resultado de la resta es: "+ resta);
        System.out.println("El resultado de la division es: "+ division);
        System.out.println("El resultado de la multiplicacion es: "+ multiplicacion);

    }

}
