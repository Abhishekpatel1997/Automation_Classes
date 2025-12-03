package java_program_classes1;

class Calculator {

    // Method 1
    public int add(int a, int b) {
        return a + b;
    }

    // Method 2 (Overloaded)
    public double add(double a, double b) {
        return a + b;
    }

    // Method 3 (Overloaded)
    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println(calc.add(5, 10));       // int method
        System.out.println(calc.add(5.5, 4.5));   // double method
        System.out.println(calc.add(1, 2, 3));    // three int method
        System.out.println(Class_access_check.i+Class_access_check.j+Class_access_check.l+Class_access_check.a);
        Class_access_check ca=new Class_access_check();
        System.out.println(ca.aa*ca.ba+ca.dd+ca.jj);
    }
}
