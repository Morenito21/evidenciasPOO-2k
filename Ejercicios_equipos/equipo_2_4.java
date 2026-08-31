public class equipo_2_4 {
    // Clase interna Persona
    static class Persona {
        private String nombre;
        private int edad;

        // Setter para nombre
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        // Getter para nombre
        public String getNombre() {
            return nombre;
        }

        // Setter para edad
        public void setEdad(int edad) {
            this.edad = edad;
        }

        // Getter para edad
        public int getEdad() {
            return edad;
        }
    }

    public static void main(String[] args) {
        Persona persona = new Persona();

        persona.setNombre("Andrea");
        persona.setEdad(16);

        System.out.println("Nombre: " + persona.getNombre());
        System.out.println("Edad: " + persona.getEdad());
    }
}
