package OOPS;

public class Passingclasstomethods {
    public static class car {
        String name;
        int seats;
        String type;
        double length;

    }

    public static void main(String[] args) {
        car c = new car();
        c.name = "Honda";
        c.length = 2.34;
        c.seats = 4;
        c.type = "SUV";
        change(c);
        System.out.println(c.seats+" ");

    }
    public static void change(car c){
        c.seats=9;

    }


}
