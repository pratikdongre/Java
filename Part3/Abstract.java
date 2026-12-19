package Part3; 

abstract class Car{
    public abstract void drive();

    public void playMusic(){
        System.out.println("PlayMusic...");
    }

}

class WagonR extends Car{
    public void drive(){
        System.out.println("WagonR... driving");
    }
}

public class Abstract {
    
    public static void main(String[] args){
        Car c1 = new WagonR();
        c1.drive();
        c1.playMusic();
    }
}
