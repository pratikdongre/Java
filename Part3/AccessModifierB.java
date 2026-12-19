package Part3;
import Part2.AccessModifierProtected;

public class AccessModifierB extends AccessModifierProtected  {
    public static void main(String[] args){
    A objA = new A();
        objA.defaultshow();
    
    AccessModifierB objProtected = new AccessModifierB();
    // System.out.println(objProtected.marks); 
    
    System.out.println(objProtected.age); 
  //  System.out.println(objProtected.marks); ss// error 
    System.out.println(objProtected.month);

    

}




}
