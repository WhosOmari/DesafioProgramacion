package desafioprogramacionii;

public class Coche extends Vehiculo implements Transportable {
    private int numeroPuertas;
    
    public Coche (String marca, String modelo, int anio, int numeroPuertas) {
        super (marca, modelo, anio);
        this.numeroPuertas = numeroPuertas;
    }
    
    public int getNumeroPuertas() {return numeroPuertas;}
    public void setNumeroPuertas (int numeroPuertas) {this.numeroPuertas = numeroPuertas;}
    
    @Override
    public void arrancar() {
        System.out.println("El coche" + getMarca() + " esta arrancando.");
    }
    
    @Override
    public void detener() {
        System.out.println("El coche" + getMarca() + " se ha detenido.");
    }
    
    @Override
    public double capacidadTransporte() {
        return 5;
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + ", Numero de puertas: " + numeroPuertas;
    }
    
    public String getInfo (boolean incluirDetalles) {
        if (incluirDetalles) {
            return getInfo() + "Detalles del coche: " + numeroPuertas + "puertas";
        } else {
            return getInfo();
        }
    }
}
