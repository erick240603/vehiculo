package mx.edu.itses.electricidad.ybee.vehiculo;

public class Motocicleta extends Vehiculo{
    private int Clilindrada;
    private boolean tienenBaul;

    public Motocicleta(int Clilindrada, boolean tienenBaul, String brand, String model, int year, double maxSpeed) {
        super(brand, model, year, maxSpeed);
        this.Clilindrada = Clilindrada;
        this.tienenBaul = tienenBaul;
    }
    
    public void hacerCaballito (){
        System.out.println("Haciendo caballito 🏍️");
    }
    
    public void plegarManillar (){
        System.out.println("Plegando manillar️");
    }

    @Override
    public String toString() {
        return "Motocicleta{" + "Clilindrada=" + Clilindrada + ", tienenBaul=" + tienenBaul + '}';
    }
    
}
