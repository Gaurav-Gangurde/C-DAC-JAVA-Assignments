public class Abs_Q3_Refrigerator extends Abs_Q3_Appliance {
    public Abs_Q3_Refrigerator(String brand, double powerConsumption) { super(brand, powerConsumption); }
    @Override 
    public void turnOn() { System.out.println("Refrigerator ON - Brand: " + brand + ", Power: " + powerConsumption + "W"); }
}
