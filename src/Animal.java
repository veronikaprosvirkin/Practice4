
public abstract class Animal {
    public abstract void speak();
}
class Cat extends Animal {
    @Override
    public void speak() {
        System.out.println("Meow");
    }
}
class Dog extends Animal {
    @Override
    public void speak() {
        System.out.println("Woof");
    }
    public void fetchStick() {
        System.out.println( "fetch stick");
    }
}