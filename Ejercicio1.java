// 🟢 Ejercicio 1 – Suma de elementos únicos

// 📌 Descripción
// Dado un arreglo de enteros, calcula la suma de los elementos que aparecen solo una vez.

// 🧪 Pruebas
// Entrada = 1, 2, 3, 2, 4, 1, 5        | Salida = 12
// Entrada = 10, 10, 20, 30 ,30, 40     | Salida = 60
// Entrada = 5, 5, 5, 5                 | Salida = 0

public class Ejercicio1 {

    public static void main(String[] args) {
        int[] numeros1 = {1, 2, 3, 2, 4, 1, 5};
        System.out.println(sumaElementosUnicos(numeros1));
        int[] numeros2 = {10, 10, 20, 30 ,30, 40};
        System.out.println(sumaElementosUnicos(numeros2));
        int[] numeros3 = {5, 5, 5, 5};
        System.out.println(sumaElementosUnicos(numeros3));
    }

    public static int sumaElementosUnicos(int[] numeros) {
        int resultado = 0;
        for (int numero: numeros){
            int apariciones = 0;
            for (int validacionNumero: numeros){
                if(numero == validacionNumero){
                    apariciones += 1;
                }
            }
            if(apariciones == 1){
                resultado += numero;
            }
        }
        return resultado;
    }
}
