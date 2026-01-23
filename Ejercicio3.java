// 🟢 Ejercicio 3 – Suma de dígitos usando recursión

// 📌 Descripción
// Dado un número entero positivo n, calcula la suma de sus dígitos usando recursión.

// 🧪 Pruebas
// Entrada = 5      | Salida = 15
// Entrada = 1      | Salida = 1
// Entrada = 0      | Salida = 0

public class Ejercicio3 {
    public static void main(String[] args) {
        int n1 = 5;
        System.out.println(sumaDigitos(n1));
        n1 = 1;
        System.out.println(sumaDigitos(n1));
        n1 = 0;
        System.out.println(sumaDigitos(n1));
    }
    public static int sumaDigitos(int n){
        if(n == 0){
            return n;
        }
        return n + sumaDigitos(n-1);
    }
}
