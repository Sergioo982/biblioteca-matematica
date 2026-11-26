

package com.mycompany.biblioteca;


public class Matematicas {

    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

   /**
 * Calcula el máximo común divisor de dos números
 * mediante el algoritmo de Euclides recursivo.
 */
public static int maximoComunDivisor(int a, int b) {
    if (b == 0) {
        return a;
    }
    return maximoComunDivisor(b, a % b);
}
}
    
