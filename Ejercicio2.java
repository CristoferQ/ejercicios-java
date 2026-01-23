
// 🟢 Ejercicio 2 – Palíndromo ignorando formato

// 📌 Descripción
// Dada una cadena, determina si es un palíndromo, ignorando:
//      espacios
//      mayúsculas/minúsculas
//      caracteres no alfanuméricos

// 🧪 Pruebas
// Entrada = Anita lava la tina                 | Salida = true
// Entrada = Java es genial                     | Salida = false
// Entrada = A man, a plan, a canal: Panama     | Salida = true

public class Ejercicio2 {
    public static void main(String[] args) {
        String palabra = "Anita lava la tina";
        System.out.println(palindromo(palabra));
        palabra = "Java es genial ";
        System.out.println(palindromo(palabra));
        palabra = "A man, a plan, a canal: Panama";
        System.out.println(palindromo(palabra));
    }
    public static boolean palindromo(String palabra) {
        palabra = palabra.trim().toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        String palabraAlReves = "";
        for (int i = palabra.length();i>=1;i--){
            palabraAlReves += palabra.charAt(i-1);
        }
        if(palabra.equals(palabraAlReves)){
            return true;
        }else{
            return false;
        }
    }
}

