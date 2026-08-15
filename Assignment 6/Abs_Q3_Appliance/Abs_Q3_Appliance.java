public abstract class Abs_Q3_Appliance {
    String brand;
    double powerConsumption;
    public Abs_Q3_Appliance(String brand, double powerConsumption) {
        this.brand = brand;
        this.powerConsumption = powerConsumption;
    }
    public abstract void turnOn();
}
