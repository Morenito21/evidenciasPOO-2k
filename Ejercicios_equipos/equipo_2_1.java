public class equipo_2_1 {
    // Clase interna Persona
    static class Persona {
        String nombre;
        int edad;
    }

    public static void main(String[] args) {
        // Crear un objeto de la clase Persona
        Persona persona1 = new Persona();

        // Dar valores a los atributos
        persona1.nombre = "Carlos";
        persona1.edad = 17;

        // Mostrar la información
        System.out.println("Nombre: " + persona1.nombre);
        System.out.println("Edad: " + persona1.edad);
    }
}
