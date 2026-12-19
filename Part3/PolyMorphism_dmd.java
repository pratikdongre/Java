package Part3;
// dynamic method dispatch
class A {
 void show(){
    System.out.println("In show A ");
}
}

class B extends A {
 public void show(){
    System.out.println("In show B");
}
}

class C extends A {
 public void show(){
    System.out.println("In show C");
}
}


public class PolyMorphism_dmd {
        public static void main(String[] args){
            A obj = new A();
            obj.show();

            obj = new B();
            obj.show();

            obj = new C();
            obj.show();
        }
}
