import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Scanner;

public class Diccionario {

    public static void main(String[] args) {
        // 1. Crear y llenar el diccionario (espanol -> ingles)
        HashMap<String, String> diccionario = crearDiccionario();

        // 2. Pasar las claves a una lista y mezclar para seleccionar aleatorias
        List<String> palabras = new ArrayList<>(diccionario.keySet());
        Collections.shuffle(palabras); // mezcla la lista
        List<String> seleccionadas = palabras.subList(0, 5); // toma las primeras 5

        // 3. Preparar Scanner para leer respuestas del usuario
        Scanner scanner = new Scanner(System.in);

        int correctas = 0;
        int incorrectas = 0;

        System.out.println("Traduce al ingles las siguientes palabras (5):\n");

        // 4. Preguntar al usuario por cada palabra seleccionada
        for (int i = 0; i < seleccionadas.size(); i++) {
            String esp = seleccionadas.get(i);
            String correcto = diccionario.get(esp);

            System.out.printf("%d) %s -> ", i + 1, esp);
            String respuesta = scanner.nextLine();

            if (normalizar(respuesta).equals(normalizar(correcto))) {
                System.out.println("  Correcto!\n");
                correctas++;
            } else {
                System.out.printf("  Incorrecto. La traduccion correcta es: %s\n\n", correcto);
                incorrectas++;
            }
        }

        // 5. Mostrar resultados finales
        System.out.println("Resultados finales:");
        System.out.println("Correctas:   " + correctas);
        System.out.println("Incorrectas: " + incorrectas);

        scanner.close();
    }

    // Diccionario sin acentos
    private static HashMap<String, String> crearDiccionario() {
        HashMap<String, String> d = new HashMap<>();

        d.put("Hola", "Hello");
        d.put("Clase", "Class");
        d.put("Gracias", "Thank you");
        d.put("Por favor", "Please");
        d.put("perro", "Dog");
        d.put("Gato", "Cat");
        d.put("Casa", "House");
        d.put("Libro", "Book");
        d.put("Escuela", "School");
        d.put("Manzana", "Apple");
        d.put("Mesa", "Table");
        d.put("Silla", "Chair");
        d.put("Agua", "Water");
        d.put("Comida", "Food");
        d.put("Carro", "Car");
        d.put("Ciudad", "City");
        d.put("Trabajo", "Work");
        d.put("Tiempo", "Time");
        d.put("Biblioteca", "Library");
        d.put("Noche", "Night");
        d.put("Amigo", "Friend");
        d.put("Familia", "Family");

        return d;
    }

    // Normaliza cadenas (minusculas y elimina espacios extra)
    private static String normalizar(String s) {
        if (s == null) return "";
        return s.trim().toLowerCase();
    }
}