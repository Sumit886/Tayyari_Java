package OOPS;
class Fraction{
    int Num;
    int Den;

    Fraction(int Num,int Den){
        this.Num=Num;
        this.Den=Den;
        simplify();

    }

    private void simplify() {
        boolean isNegative =(Num*Den<0)?true: false;
        Num=Math.abs(Num);
        Den=Math.abs(Den);
        if (isNegative) Num=-Num;
        int gcd=hcf(Num,Den);
         Num=Num/gcd;
         Den=Den/gcd;
    }
    int hcf(int a,int b){
        if(a==0)return b;
        return hcf(b%a,a);
    }

    void print(){
        System.out.println(Num+" "+"/" +Den);
    }

    void add(Fraction f) {
        Num=Num*f.Den+f.Num*Den;
        Den=Den*f.Den;
        simplify();
    }

    void divide(Fraction f){
        Num=Num*f.Den;
        Den=Den*f.Num;
        simplify();
    }
}

public class FractionClass {
    public static void main(String[] args) {
        Fraction f1=new Fraction(1,8);
        Fraction f2=new Fraction(-5,8);
        f1.print();
        f1.add(f2);
        f1.print();
        Fraction f3=new Fraction(-50,100);
        f3.print();


    }
}
