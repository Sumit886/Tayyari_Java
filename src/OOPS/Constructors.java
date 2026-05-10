package OOPS;

public class Constructors {
    public static class car {
        String name;
        int price;

        car() {    //default value

        }

        car(String s, int p) {
            name = s;
            price = p;
                                      // this is the concept of constructor overloading
        }

        car(int p, String s) {
            price = p;
            name = s;
        }


        void print() {
            System.out.println(name + " " + price);
        }
    }
    public static void main(String[] args) {
        car c1=new car("Honda Amaze",1240000);
        c1.print();
        car c2=new car(100000,"Alto");
        c2.print();
    }

}
