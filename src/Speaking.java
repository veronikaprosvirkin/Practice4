
public class Speaking {
    public static void main(String[] args) {
        Animal a = new Dog();
        Animal b = new Cat();
        if (a instanceof Dog) {
            Dog myDog = (Dog) a;
            myDog.fetchStick();
        }
        if (b instanceof Dog) {
            Dog myDog = (Dog) b;
            myDog.fetchStick();
        } else {
            System.out.println("I'm not a dog");
        }
    }
}
