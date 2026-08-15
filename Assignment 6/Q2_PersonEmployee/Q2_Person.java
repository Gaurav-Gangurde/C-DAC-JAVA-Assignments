public class Q2_Person {
    String name;
    int age;
    
    public void SetData(String name) { this.name = name; }
    public void SetData(String name, int age) { this.name = name; this.age = age; }
    public void GetData() { System.out.println("Person Name: " + name + ", Age: " + age); }
}
