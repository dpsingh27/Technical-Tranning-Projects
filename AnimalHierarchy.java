// Base Class
class Animal {
    protected String name;

    // Constructor
    public Animal(String name) {
        this.name = name;
    }

    // Virtual Method (to be overridden)
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }

    // Display Method
    public void display() {
        System.out.println("Animal Name: " + name);
    }
}

// Derived Class - Dog
class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    // Overriding makeSound()
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof Woof!");
    }
}

// Derived Class - Cat
class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    // Overriding makeSound()
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow Meow!");
    }
}

// Derived Class - Cow
class Cow extends Animal {

    public Cow(String name) {
        super(name);
    }

    // Overriding makeSound()
    @Override
    public void makeSound() {
        System.out.println(name + " says: Moo Moo!");
    }
}

// Main Class
public class AnimalHierarchy {
    public static void main(String[] args) {

        // Runtime Polymorphism using base class reference
        Animal animal;

        animal = new Dog("Buddy");
        animal.display();
        animal.makeSound();

        System.out.println("-------------------");

        animal = new Cat("Whiskers");
        animal.display();
        animal.makeSound();

        System.out.println("-------------------");

        animal = new Cow("Bella");
        animal.display();
        animal.makeSound();
    }
}
