package desafioprogramacionii;

public class Camion extends Vehiculo implements Transportable {
    private double capacidadCarga;
    
    public Camion (String marca, String modelo, int anio, double capacidadCarga) {
        super (marca, modelo, anio);
        this.capacidadCarga = capacidadCarga;
    }
    
    public double getCapacidadCarga() {return capacidadCarga;}
    public void setCapacidadCarga (double capacidadCarga) {this.capacidadCarga = capacidadCarga;}
    
    @Override
    public void arrancar() {
        System.out.println("El camion" + getMarca() + "esta encendiendo su motot diesel.");
    }
    
    @Override
    public void detener() {
        System.out.println("El camion" + getMarca() + "ha frenado completamente.");
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + ", Capacidad de carga: " + capacidadCarga;
    }
        
    @Override
    public double capacidadTransporte() {
        return capacidadCarga;
    } 
}
