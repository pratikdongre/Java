package Part3;

class A {
    public void show1(){
        System.out.println("In A show");
    }
}

class B extends A {
    public void show2(){
        System.out.println("In B Show");
    }
}

public class Casting {

    public static void main(String[] args){
        // typecasting
        // double p = 3.14;
        // int pp = (int) p;
        // System.out.println(pp);

        
        // upcasting 
        // going from child to parentclass (implicit)

        A obj =(A) new B();
        // same as A obj = new B();


        obj.show1();
        B obj1 =(B) obj;
        obj1.show1();
        obj1.show2();
    }

}
