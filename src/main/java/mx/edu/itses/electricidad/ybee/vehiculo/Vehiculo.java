package mx.edu.itses.electricidad.ybee.vehiculo;

public class Vehiculo {
    private  String brand;
    private  String model;
    private  int year;
    private  double maxSpeed;

    public Vehiculo(String brand, String model, int year, double maxSpeed) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.maxSpeed = maxSpeed;
    }
    
    public void accelerate (){
        System.out.println(this.brand+" "+this.model+" está acelerando");
    }
    
    public void stop (){
        System.out.println(this.brand+" "+this.model+" está frenando");
    }
    @Override
    public String toString() {
        return "brand=" + brand + ", model=" + model + ", year=" + year + ", maxSpeed=" + maxSpeed;
    }
    
}
