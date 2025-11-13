//Base class
class Animal {
    String name;

    //Constructor
    Animal(String name) {
        this.name = name;
    }

    //Method
    void speak() {
        System.out.println(name + " makes a sound.");
    }
}

//Inheritance class
class Dog extends Animal {
    Dog(String name) {
        super(name); //Calls parent constructor
    }

    //Method Overriding
    @Override
    void speak() {
        System.out.println(name + " barks.");
    }
}

//Another derived class
class Cat extends Animal {
    Cat(String name) {
        super(name);
    }

    @Override
    void speak() {
        System.out.println(name + " meows.");
    }
}

//Main class
public class Task3 {
    public static void main(String[] args) {
        //Object creation
        Animal generic = new Animal("Some Animal");
        Animal dog = new Dog("Dog");     //Polymorphism
        Animal cat = new Cat("Cat");  //Polymorphism

        //Method calls
        generic.speak();
        dog.speak();
        cat.speak();
    }
}