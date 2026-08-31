// Simulación de cómo un auto acelera, frena y mantiene su información actualizada
public class equipo_2_5 {
    // Atributos (propiedades del objeto)
    String marca;
    int velocidad;

    // Métodos (comportamientos del objeto)
    void acelerar() {
        velocidad = velocidad + 10;
        System.out.println("El vehículo aceleró.");
    }

    void frenar() {
        velocidad = velocidad - 10;
        System.out.println("El vehículo frenó.");
    }

    void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Velocidad actual: " + velocidad + " km/h");
    }

    public static void main(String[] args) {
        // Crear un objeto del tipo equipo_2_5
        equipo_2_5 carro = new equipo_2_5();
        carro.marca = "Toyota";
        carro.velocidad = 0;

        // Probar métodos
        carro.mostrarInformacion();
        carro.acelerar();
        carro.mostrarInformacion();
        carro.frenar();
        carro.mostrarInformacion();
    }
}
