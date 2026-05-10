package OOP;
class Students{
    String name="Sourav";
    private int roll;
    double cgpa;
    int setter(){
        return roll=67;
    }


}

public class PrivateKeyword {
    public static void main(String[] args) {
        Students s1=new Students();
        s1.name="Sumit";
        System.out.println(s1.setter());

    }
}
