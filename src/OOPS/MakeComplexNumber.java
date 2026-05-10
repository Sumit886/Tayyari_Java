package OOPS;

class ComplexNumber{
    int x;
    int y;
    ComplexNumber(int x, int y){
        this.x=x;           //this operator used here
        this.y=y;
    }
   void print(){
       if(y>0)System.out.println(x+ "+"+" "+  y+ "i");
       else {
           System.out.println(x+ "-"+" "+ -y+"i ");
       }
    }

    public void add(ComplexNumber Z2) {
        x+=Z2.x;        //yha Z1 Z2 dena k jarurat nhi h hm directly sirf Z likh skte h
        y+=Z2.y;         //Z1 complex number k leke Z2 m add kiye h
    }

    public void multiply(ComplexNumber Z) {
        x=x*Z.x-y*Z.y;
        y=Z.y*x+Z.x*y;   //yha pr doubt h
    }
}
public class MakeComplexNumber {
    public static void main(String[] args) {
        ComplexNumber Z1= new ComplexNumber(2,6);
        ComplexNumber Z2= new ComplexNumber(4,-9);

        Z1.print();
        Z2.print();
        Z1.add(Z2);
        Z1.print();
        Z2.multiply(Z1);
        Z2.print();
    }
}
