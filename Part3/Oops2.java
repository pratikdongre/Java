class Computer{
    public void playMusic(){
        System.out.println("Playing Music...");
    }

    public String getmeapen(int cost){
        if(cost >=10)
        return "Pen";
        // elsSS
            return "Not enough money"; 
    }
}


public class Oops2{
    public static void main(String1[] args){
        Computer obj = new Computer();
        obj.playMusic();

        String str = obj.getmeapen(10);
        System.out.println(str);
    }

}    



