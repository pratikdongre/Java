package Part3;

class A {
    int age= 10;
    public void show(){
        System.out.println("In show");
    }

    public static void show1()
    {
        System.out.println("Static method");
    }
    class B {
        public void config(){
            System.out.println("in Config " + age);
        }
    }

    static class C {
        public void configStatic(){
            System.out.println("In COnfig ");
        }
    }
}
public class InnerClass {
    public static void main(String[] args){
        A objA = new A();
        
        A.B obj1= objA.new B();
        obj1.config();
        A.show1();

        A.C obj2 = new A.C();
        obj2.configStatic();

        
    }
}
