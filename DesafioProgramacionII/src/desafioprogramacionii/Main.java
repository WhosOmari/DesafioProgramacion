package desafioprogramacionii;

public class Main {
    public static void main(String[] args) {
        Vehiculo primerVehiculo = new Coche(" Toyota", "Corolla", 2020, 4);
        Vehiculo segundoVehiculo = new Moto (" Honda", "CBR", 2022, "Deportiva");
        Vehiculo tercerVehiculo = new Camion (" Volvo", "FM", 2021, 10);
        
        Vehiculo[] listaVehiculos = {primerVehiculo, segundoVehiculo, tercerVehiculo};
        
        for (int i = 0; i < listaVehiculos.length; i++) {
            Vehiculo vehiculoActual = listaVehiculos[i];
            vehiculoActual.arrancar();
            vehiculoActual.detener();
            System.out.println(vehiculoActual.getInfo());
            
            if (vehiculoActual instanceof Transportable) {
                Transportable t = (Transportable) vehiculoActual;
                System.out.println("Capacidad de transporte: " + t.capacidadTransporte());
            }
            
            System.out.println();
        }
    }
    
}
