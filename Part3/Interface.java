package Part3;

interface A 
{
    int age = 4; // final static
    void show(); // methods are public abstract
    void config();
}


interface X {
    void run();
}
interface Y extends X{
    
}

class B implements A,Y {
    public void show(){
        System.out.println("In Show" + A.age);
    }
    public void config(){
        System.out.println("In Config");
    }
    public void run(){
        System.out.println("Running...");
    }
}

public class Interface {

    public  static void main(String[] args){
        B obj = new B();
        obj.config();
        obj.show();
        obj.run();
        
        
    }
}
