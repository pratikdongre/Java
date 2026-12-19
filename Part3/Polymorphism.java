
class A {
    public void show(){
        System.out.println("From A show");
    }
}

class B extends A {
    public void show(){
        System.out.println("From B Show");
    }
}


public class Polymorphism {
    public static void main(String[] args){
        A obj  = new B();
        obj.show();
    }
    

}
