
class A {

    public A(){
        System.out.println("Object Created");
    }

    public void show(){
        System.out.println("In A show ");
    }
}

public class Anonymous {
    public static void main(String[] args){
        new A().show(); //  Anonymous object 
        new A().show(); // Anonymous object


    }    
}
