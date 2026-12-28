abstract class Animal {
    abstract void makeSound();
    void sleep() {
        System.out.println("Animal is sleeping.");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Dog says woof.");
    }
    void accessParentMethodThroughChild() {
        // An abstract class cannot be instantiated; use a child object and parent reference.
        Animal animal = new Dog();
        animal.sleep();
    }
}

public class Program2 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.accessParentMethodThroughChild();
    }
}
