// class Computer{
//     public void playMusic(){
//         System.out.println("Playing Music...");
//     }

//     public String getmeapen(int cost){
//         if(cost >=10)
//         return "Pen";
//         // else
//             return "Not enough money"; 
//     }
// }


// public class Oops2{
//     public static void main(String[] args){
//         Computer obj = new Computer();
//         obj.playMusic();

//         String str = obj.getmeapen(10);
//         System.out.println(str);
//     }

// }

class Computer {
    public void playMusic(){
        System.out.println("Raaton mei aana");
    }

    public String getMeAString(int cost){
        if(cost >= 5)
  return "Pen";
        
         
            return "Aukaad";
          
    }
}

public class Oops2{
    public static void main(String[] args){

        Computer obj = new Computer();
        obj.playMusic();
        int money = 0;
        String result = obj.getMeAString(money);
        System.out.println(result);

    }
}

