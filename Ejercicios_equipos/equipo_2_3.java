// Sobrecarga de métodos
public class equipo_2_3 {

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();
        System.out.println("Suma de 5 y 10: " + calc.sumar(5, 10));
        System.out.println("Suma de 5, 10 y 15: " + calc.sumar(5, 10, 15));
        System.out.println("Suma de 5.5 y 10.2: " + calc.sumar(5.5, 10.2));
    }

    static class Calculadora {
        // Método para sumar dos enteros
        int sumar(int a, int b) {
            return a + b;
        }

        // Método para sumar tres enteros
        int sumar(int a, int b, int c) {
            return a + b + c;
        }

        // Método para sumar dos decimales
        double sumar(double a, double b) {
            return a + b;
        }
    }
}
