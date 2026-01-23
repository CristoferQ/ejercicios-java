// 🟢 Ejercicio 4 – Potencia usando recursión

// 📌 Descripción
// Implementa una función recursiva que calcule base^exponente.

// 🧪 Pruebas
// Entrada = 2, 3   | Salida = 8
// Entrada = 5, 0   | Salida = 1
// Entrada = 3, 1   | Salida = 3

public class Ejercicio4 {
    public static void main(String[] args) {
        int n1 = 2;
        int n2 = 3;
        System.out.println(potencia(n1,n2));
        n1 = 5;
        n2 = 0;
        System.out.println(potencia(n1,n2));
        n1 = 3;
        n2 = 1;
        System.out.println(potencia(n1,n2));
    }
    public static int potencia(int n1, int n2){
        if (n2 == 0){
            return 1;
        }else{
            return n1 * potencia(n1, n2 - 1);
        }
    } 
}
