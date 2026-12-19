// loss decoupled 
// developer obj is not depeneding on laptop or desktop 
// dependent on computer instead which is abstract or interface 
package Part3;

interface Computer {
   void code();
}
class Laptop implements Computer{
    public void code(){
        System.out.println("code, compile and run");
    }
}

class Desktop implements Computer{
    public void code(){
        System.out.println("code, compile and run : Faster");
    }
}

class Developer{
    //  public void devApp(Laptop system){
    //     // System.out.println("Coding...");
    //     system.code();
    //  }
    public void devApp(Computer system){
        system.code();
    }
}


public class Interface1 {
    public static void main(String[] args){

        // Laptop lap  = new Laptop();
        Computer lap = new Laptop();
        // Computer desk = new Desktop();
        Desktop desk = new Desktop();
        Developer Pratik = new Developer();
        Pratik.devApp(desk);
    }    
}
