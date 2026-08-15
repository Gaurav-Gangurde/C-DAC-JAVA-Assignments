public class Abs_Q3_WashingMachine extends Abs_Q3_Appliance {
    public Abs_Q3_WashingMachine(String brand, double powerConsumption) { super(brand, powerConsumption); }
    @Override 
    public void turnOn() { System.out.println("Washing Machine ON - Brand: " + brand + ", Power: " + powerConsumption + "W"); }
}
