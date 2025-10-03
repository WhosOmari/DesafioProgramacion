package desafioprogramacionii;

public class Moto extends Vehiculo implements Transportable {
    private String tipo;
    
    public Moto (String marca, String modelo, int anio) {
        super (marca, modelo, anio);
    }

    public Moto (String marca, String modelo, int anio, String tipo) {
        super (marca, modelo, anio);
        this.tipo = tipo;
    }
    
    @Override
    public void arrancar() {
        System.out.println("La moto" + getMarca() + " esta rugiendo.");
    }
    
    @Override
    public void detener() {
        System.out.println("La moto" + getMarca() + " se ha apagado.");
    }
    
    @Override
    public double capacidadTransporte() {
        return 2;
    }
    
    @Override
    public String getInfo() {
        return super.getInfo() + ", Tipo de moto: " + tipo;
    }
}
