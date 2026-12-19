package Part3;


// final class Calc to stop inheritance 
class Calc{
   final public void show(){
        System.out.println("BY pratik");
    }

    public void add(int a,int b){
        System.out.println(a+b);
    }
}

class AdvCalc extends Calc{

    // public void show(){

    // } error 
    
}

public class Final {
    public  static void main(String[] args){
        final double PIE = 3.14;

        // PIE = 5; eerror 

        System.out.println(PIE);

        AdvCalc obj = new AdvCalc();
        obj.show();

    }
}
