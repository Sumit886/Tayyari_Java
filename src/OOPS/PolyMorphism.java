package OOPS;

public class PolyMorphism {
    public static class Dog {
        void speak() {
            System.out.println("Bhau Bhau");

        }
    }

    public static class Lion {
        void speak() {
            System.out.println("GRRRR");
        }
    }

    public static class Human {
        void speak() {
            System.out.println("Hello");
        }
    }

    public static void main(String[] args) {
        Dog d =new Dog();
        Lion l=new Lion();
        Human h=new Human();

        d.speak();
        l.speak();
        h.speak();

    }
}