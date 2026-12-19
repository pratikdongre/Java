package Part3;
class Laptop{
    String model;
    int price;

    public String toString(){
        return model + " : " + price ;
    }
    
}

public class Objects {
    
    public static void main(String[] args){
        Laptop obj1 = new Laptop();
        obj1.model = "Lenovo yoha";
        obj1.price = 100;

        Laptop obj2 = new Laptop();
        obj2.model = "Lenovo yoha";
        obj2.price = 100;

        // System.out.println(obj);
        // System.out.println(obj.toString());

        System.out.println(obj1 == obj2);
        System.out.println(obj1.equals(obj2));

    }

}
