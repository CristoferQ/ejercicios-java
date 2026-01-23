// 🟢 Ejercicio 5 – Contar caracteres usando recursión

// 📌 Descripción
// Dada una cadena y un carácter c, cuenta cuántas veces aparece c usando recursión.

// 🧪 Pruebas
// Entrada = banana, a      | Salida = 3
// Entrada = java, z        | Salida = 0
// Entrada = aaaa, a        | Salida = 4

public class Ejercicio5 {
    public static void main(String[] args) {
        String palabra = "banana";
        Character caracter = 'a';
        System.out.println(contarCaracteres(palabra, caracter));
        palabra = "java";
        caracter = 'z';
        System.out.println(contarCaracteres(palabra, caracter));
        palabra = "aaaa";
        caracter = 'a';
        System.out.println(contarCaracteres(palabra, caracter));
    }
    public static int contarCaracteres(String palabra, char caracter){
        if(palabra.length() == 0){
            return 0;
        }
        if(palabra.charAt(palabra.length() - 1) != caracter){
            return 0 + contarCaracteres(palabra.substring(0, palabra.length() - 1), caracter);
        }else{
            return 1 + contarCaracteres(palabra.substring(0, palabra.length() - 1), caracter);
        }
    }
}
