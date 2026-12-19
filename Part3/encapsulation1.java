// // how it is stored as one unit

// class Human {
//     private String name;
//     private int age;

//     public Human(String name, int age){
//         this.name = name;
//         this.age = age;
//     }

//     public int getAge(){
//         return age;
//     }

//     public String getName(){
//         return name;
//     }
//     public void setName(String n){
//         this.name = n;
//     }

//     public void setAge(int n){
//         this.age = n;
//     }
// }

// public class encapsulation1 {
//     public static void main(String[] args){
//         Human h1 = new Human("pratik", 22);
//         h1.setName("Pratik"); 
//         System.out.println(h1.getName());

//     }
// }

class Human {
    private String name;
    private int age;

    public Human(){
        age = 12;
        name = "john";
    }

    public Human(int age,String name){
        System.out.println("constructor");
        this.age = age;
        this.name = name;
    }

    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void setName(String name){
        this.name = name;
    }
}

public class encapsulation1{
    public static void main(String[] args){
        Human h1 = new Human(25,"monu");
        Human h2 = new Human();
        // h1.setAge(30);
        // h1.setName("Pratik");

        
        System.out.println(h1.getName() + " " + h1.getAge());
        System.out.println(h2.getName() + " " + h2.getAge());

    }
}