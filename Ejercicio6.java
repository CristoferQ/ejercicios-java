// 🟢 Ejercicio 6 – Invertir cadena

// 📌 Descripción
// Invierte una cadena usando recursión.

// 🧪 Pruebas
// Entrada = hola   | Salida = aloh
// Entrada = a      | Salida = a
// Entrada = java   | Salida = avaj

public class Ejercicio6 {
    public static void main(String[] args) {
        String palabra = "hola";
        System.out.println(invertirCadena(palabra));
        palabra = "a";
        System.out.println(invertirCadena(palabra));
        palabra = "java";
        System.out.println(invertirCadena(palabra));
    }
    public static String invertirCadena(String palabra){
        if(palabra.length() <= 1){
            return palabra;
        }else{
            return invertirCadena(palabra.substring(1)) + palabra.charAt(0);
        }
    }
}
