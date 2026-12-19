package Part3;

class A { 
private int age = 10;
private void show1(){
    System.out.println("private method");
}

void defaultshow(){
    System.out.println("defualshow");
}
}

public class AccessModifierA {
private int marks = 10;
private static  void show(){
    System.out.println("private method");
}

public static void main(String[] args){

    A Aobj = new A(); 
    // Aobj.show();// private not accessible 
    Aobj.defaultshow();
    show();

}

}
