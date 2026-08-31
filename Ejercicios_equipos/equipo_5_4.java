public class equipo_5_4 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            if (i == 2) {
                continue; // Salta el número 2
            }
            if (i == 4) {
                break; // Detiene el ciclo por completo al llegar al 4
            }
            System.out.println(i); // Imprimirá 1 y 3
        }
    }
}
