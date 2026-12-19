package Part3;
public class Wrapper {
        public static void main(String[] args){
            int num = 7;
            // Integer num1 =  new Integer(8) ; // boxing 
            Integer  num1 = num; // autoboxing 

            int num2 = num1.intValue(); // unboxing 
            int num3 = num1; // autounboxing 


            String s = "12";

            Integer ss = Integer.parseInt(s);
            System.out.println(ss);

        }
}
