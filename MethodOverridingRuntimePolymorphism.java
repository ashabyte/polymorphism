// Superclass
class Animal {
    public void sound() {
        System.out.println("Animal makes a sound");
    }
}

// Subclass 1
class Dog extends Animal {
    // Method overriding
    @Override
    public void sound() {
        System.out.println("Dog makes a sound: Guk! Guk!");
    }
}

// Subclass 2
class Cat extends Animal {
    // Method overriding
    @Override
    public void sound() {
        System.out.println("Cat makes a sound: Miaw! Miaw!");
    }
}

// Penggunaan polymorphism
public class MethodOverridingRuntimePolymorphism {
    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        Animal myDog = new Dog();//polymorphism animal references, objek Dog
        Animal myCat = new Cat();//polymorphism animal references, objek Cat
        
        myAnimal.sound();  // Output: Animal makes a sound
        myDog.sound();     // Output: Dog makes a sound: Guk! Guk!
        myCat.sound();     // Output: Cat makes a sound: Miaw! Miaw!
    }
}