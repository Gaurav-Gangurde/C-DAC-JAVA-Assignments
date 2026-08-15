public class Q1_Box {
    double length, breadth, height;
    
    public Q1_Box() { length = breadth = height = 0; }
    
    public Q1_Box(double l, double b, double h) { length = l; breadth = b; height = h; }
    
    public void setLength(double l) { length = l; }
    public void setBreadth(double b) { breadth = b; }
    public void setHeight(double h) { height = h; }
    
    public double getArea() { return 2 * (length * breadth + breadth * height + height * length); }
}
