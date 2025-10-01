package mx.edu.itses.electricidad.ybee.vehiculo;

public class Camion extends Vehiculo{
    private double capacidadCarga;
    private int numeroEjes;

    public Camion(double capacidadCarga, int numeroEjes, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    public void cargarMercancia (){
        System.out.println("Cargando mercancia en el camion");
    }
    
    public void descargarMercancia (){
        System.out.println("Descargando mercancia en el camion");
    }

    @Override
    public String toString() {
        return "Camion{" + "capacidadCarga=" + capacidadCarga + ", numeroEjes=" + numeroEjes + '}';
    }
    
}
