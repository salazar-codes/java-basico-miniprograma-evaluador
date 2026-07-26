public class MainApplication {

    // Método que convierte una nota en un mensaje
    public static String evaluar(int nota) {
        if (nota >= 17) {
            return "¡Excelente!";
        } else if (nota >= 13) {
            return "Vas bien, sigue así";
        }
        return "A repasar esa parte";
    }

    public static void main(String[] args) {
        String[] temas = {"Variables", "Condicionales", "Bucles", "Arrays"};
        int[] notas = {18, 14, 11, 16};

        System.out.println("=== Tu progreso en Java ===");

        int suma = 0;
        for (int i = 0; i < temas.length; i++) {
            System.out.println(temas[i] + ": " + notas[i] + " → " + evaluar(notas[i]));
            suma = suma + notas[i];
        }

        double promedio = (double) suma / notas.length;
        System.out.println("Promedio general: " + promedio);

        if (promedio >= 13) {
            System.out.println("Estás listo para el siguiente nivel: POO 🚀");
        } else {
            System.out.println("Repasa esta guía una vez más. ¡Tú puedes!");
        }
    }
}