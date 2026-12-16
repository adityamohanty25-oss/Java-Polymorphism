
import java.util.Scanner;

class Calculator {

    // Compile-time Polymorphism: Method Overloading
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }

    double add(double a, double b) {
        return a + b;
    }
}

class Animal {

    // Method to be overridden
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {

    // Runtime Polymorphism: Method Overriding
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat meows");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Method Overloading
        Calculator calc = new Calculator();

        System.out.println("=== Method Overloading ===");

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Sum of two integers: "
                + calc.add(a, b));

        System.out.print("Enter three integers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        System.out.println("Sum of three integers: "
                + calc.add(x, y, z));

        System.out.print("Enter two decimal numbers: ");
        double p = sc.nextDouble();
        double q = sc.nextDouble();

        System.out.println("Sum of decimal numbers: "
                + calc.add(p, q));

        // Method Overriding
        System.out.println("\n=== Method Overriding ===");

        Animal animal;

        animal = new Dog();
        animal.sound();

        animal = new Cat();
        animal.sound();

        sc.close();
    }
}
