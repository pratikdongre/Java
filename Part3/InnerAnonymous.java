package Part3;

class A {
    public void show(){
        System.out.println("In show");
    }
}

abstract class B {
    public abstract void show1();
}
public class InnerAnonymous {
    public static void main(String[] args){
        A obj  = new A(){
            public void show(){
                System.out.println("in new show");
            }

            
        };

        obj.show();

        B obj1 = new B(){
            public void show1(){
                System.out.println("in new show1");
            }
        };

        obj1.show1();
    }
}
