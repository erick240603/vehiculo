package mx.edu.itses.electricidad.ybee.vehiculo;

public class Automovil extends Vehiculo{
    private int numeroPuertas;
    private String tipoCombustible;

    public Automovil(int numeroPuertas, String tipoCombustible, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }
    
    public void abrirMaletero(){
        System.out.println("Abriendo maletero");
    }
    
    public void usarClimatizador(){
        System.out.println("Usando climatizador");
    }

    @Override
    public String toString() {
        return "Automovil{" + "numeroPuertas=" + numeroPuertas + ", tipoCombustible=" + tipoCombustible + '}';
    }
    
    
}
