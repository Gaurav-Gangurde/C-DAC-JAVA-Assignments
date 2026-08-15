public class Q1_Box3d extends Q1_Box {
    public Q1_Box3d(double l, double b, double h) { super(l, b, h); }
    
    public double getVolume() { return length * breadth * height; }
}
