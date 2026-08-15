public class Abs_Q3_Microwave extends Abs_Q3_Appliance {
    public Abs_Q3_Microwave(String brand, double powerConsumption) { super(brand, powerConsumption); }
    @Override 
    public void turnOn() { System.out.println("Microwave ON - Brand: " + brand + ", Power: " + powerConsumption + "W"); }
}
