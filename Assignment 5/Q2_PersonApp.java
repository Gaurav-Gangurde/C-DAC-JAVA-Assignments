class Person {
    private String name;
    private int age;
    private String country;

    public void setName(String name) { 
        this.name = name; 
    }
    
    public String getName() { 
        return name; 
    }

    public void setAge(int age) { 
        this.age = age; 
    }
    
    public int getAge() { 
        return age; 
    }

    public void setCountry(String country) { 
        this.country = country; 
    }
    
    public String getCountry() { 
        return country; 
    }

    public void printDetails() {
        System.out.println("Name: " + name + ", Age: " + age + ", Country: " + country);
    }
}

public class Q2_PersonApp {
    public static void main(String[] args) {
        Person p = new Person();
        
        // Setting attributes
        p.setName("Bob");
        p.setAge(25);
        p.setCountry("USA");
        
        // Printing details
        p.printDetails();
    }
}
