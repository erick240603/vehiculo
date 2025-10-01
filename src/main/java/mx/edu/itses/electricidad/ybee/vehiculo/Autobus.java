package mx.edu.itses.electricidad.ybee.vehiculo;

public class Autobus extends Vehiculo {
    private int capacidadPasajeros;
    private boolean tieneAireAcondicionado;

    public Autobus(int capacidadPasajeros, boolean tieneAireAcondicionado, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.capacidadPasajeros = capacidadPasajeros;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }
    
    private void abrirPuertas (){
        System.out.println("Abriendo las puertas del autobus");
    }
    
    private void cobrarPasaje (){
        System.out.println("Cobrando pasaje a los pasajeros");
    }

    @Override
    public String toString() {
        return "Autobus{" + "capacidadPasajeros=" + capacidadPasajeros + ", tieneAireAcondicionado=" + tieneAireAcondicionado + '}';
    }
    
}
