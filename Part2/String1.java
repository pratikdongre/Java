import java.util.*;
public class String1 {

    // public static void part1(){
    //        String name = "pratik";

    //     String firstname = new String("Monu");

    //     name = name + " Dongre";

    //     String s1 = "navin";
    //     String s2 = "navin";

    //     System.out.println(s1 ==s2);

    //     System.out.println(name);
    // }

    // public static void part2(){
    //     StringBuffer sb = new StringBuffer("pratik");
    //     System.out.println(sb.capacity());
    //     System.out.println(sb.length());

    //     sb.append(" dongre");
    //     System.out.println(sb);
    //     sb.setLength(30);
    //     sb.ensureCapacity(100);
    //     sb.deleteCharAt(1);
    //     sb.insert(6 , "java ");
    //     String str = sb.toString();

    //     System.out.println(str + " " + sb);
    // }

    public static void part1(){
        String name = "pratik";
        String firstname = new String("pratik");
        // name = name + " Dongre";
        
        String s1 = "navin";
        String s2 = "navin";
        System.out.println(s1 == s2); // true
        System.out.println(s1.equals(s2)); // true 

        // 
        System.out.println(name == firstname); // false 
        System.out.println(name.equals(firstname)); // true 
        name.charAt(0);
        name.concat(firstname);
        System.out.println(name);
    }

    public static void part2(){
        StringBuffer sb = new StringBuffer("pratik");
        System.out.println(sb.capacity());
        System.out.println(sb.length());

        sb.setLength(30);
        sb.ensureCapacity(100);
        sb.append(" Dongre");
        System.out.println(sb);

        sb.insert(8,"Dilip ");
        sb.deleteCharAt(3);
        System.out.println(sb);

        String str = sb.toString();
        System.out.println(str);
        
    }

    public static void main(String[] args){
     
        part2();

        // part1();
    }
}
