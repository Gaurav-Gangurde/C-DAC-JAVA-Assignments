class Calculator {
    private double num1;
    private double num2;

    public Calculator(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }

    public double add() { 
        return num1 + num2; 
    }
    
    public double subtract() { 
        return num1 - num2; 
    }
    
    public double multiply() { 
        return num1 * num2; 
    }
    
    public double division() { 
        if (num2 != 0) {
            return num1 / num2; 
        } else { 
            System.out.println("Error: Divide by zero"); 
            return 0; 
        }
    }
    
    public double modulus() { 
        if (num2 != 0) {
            return num1 % num2; 
        } else {
            System.out.println("Error: Modulus by zero"); 
            return 0; 
        }
    }
}

public class Q8_CalculatorApp {
    public static void main(String[] args) {
        double n1 = 15.0;
        double n2 = 4.0;
        Calculator calc = new Calculator(n1, n2);
        
        System.out.println("Calculator initialized with numbers: " + n1 + " and " + n2);
        System.out.println("Addition: " + calc.add());
        System.out.println("Subtraction: " + calc.subtract());
        System.out.println("Multiplication: " + calc.multiply());
        System.out.println("Division: " + calc.division());
        System.out.println("Modulus: " + calc.modulus());
    }
}
