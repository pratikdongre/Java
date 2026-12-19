


class A {
    public A(){
        super();
        System.out.println("in A");
    } 
    public A(int a){
        super();
        System.out.println("in A parameterized constructor");
    }
}



class B extends A {
    public B(){
        super();
        
        System.out.println("in B");
    } 
    public B(int a){
        // super();
        // this();
        super(a);
        System.out.println("in B parameterized constructor");
    }
}


public class ThisSuper {

    
public static void main(String[] args){
    B obj = new B(4);
}

}
