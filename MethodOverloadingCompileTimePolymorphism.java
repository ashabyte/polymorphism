class Calculator {
    
    public int add(int a, int b) {
        return a + b;
    }
    
    public int add(int a, int b, int c) {
        return a + b + c;
    }
    
    public double add(double a, double b) {
        return a + b;
    }
}

// Penggunaan
public class MethodOverloadingCompileTimePolymorphism {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        
        System.out.println(calc.add(5, 10));           // Memanggil add(int, int)
        System.out.println(calc.add(5, 10, 15));       // Memanggil add(int, int, int)
        System.out.println(calc.add(5.5, 10.5));       // Memanggil add(double, double)
    }
}