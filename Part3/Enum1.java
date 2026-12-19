package Part3;
enum Laptop {
    Macbook(2000),Lenovo(1500),HP();

    private int price;

    private Laptop(){
        this.price = 100;
    }

    private Laptop(int price){
        this.price = price;
    }

    public int getPrice(){
        return this.price;
    }

    public void setPrice(int price){
        this.price = price;


    }

}

public class Enum1 {

    public static void main(String[] args){
        // Laptop lap = Laptop.Macbook;
        // System.out.println(lap + " " + lap.getPrice());

        for(Laptop lap : Laptop.values()){
            System.out.println(lap + " " + lap.getPrice());
        }
    }
    
}
