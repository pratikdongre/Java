class Mobile {
    String name;
    static String type;
    int price;


    public Mobile(){
        name = "";
        price = 200;
        System.out.println("in default constructor");
    }

    static {
        type = "Phone";
        System.out.println("in static");
    }


}


public class Static1 {

public static void main(String[] args) throws  ClassNotFoundException{

// Mobile m1 = new Mobile();
// Mobile m2 = new Mobile();

Class.forName("Mobile");



}    
}
