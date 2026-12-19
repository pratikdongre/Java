
 class Mobile {
static String type;
int price ;
String brand;

public void show(){
System.out.println("brand :- " + brand  + " price :- " + price + " type :- " + type );
}

public static void show1(Mobile obj){
    
    System.out.println("brand :- " + obj.brand  + " price :- " + obj.price + " type :- " + type );
}


}

public class Static {
    public static void main(String [] args){
    Mobile m1 = new Mobile();
    Mobile m2 = new Mobile();

    m1.brand = "apple";
    m1.price = 1500;
    // m1.type = "smartphone";
    Mobile.type = "smartphone";

    m2.brand = "samsung";
    m2.price = 1200;
    // m2.type = "smartphone";
    

    // m1.type = "phone"; 
    Mobile.type = "phone";

        m1.show();
        m2.show();

    Mobile.show1(m1);    
    Mobile.show1(m2);    


    }
}
