package OOPS;


public class userdefineddatatype {
    public static class student{
        String name ;
        int roll;
        double cgpa;

    }

    public static void main(String[] args) {
        student s1 =new student();
        s1.name ="Sumit";
       s1.roll=21;
       s1.cgpa= 8.2;

        System.out.println(s1.name+" "+s1.roll+ "  "+s1.cgpa);

    }
}
