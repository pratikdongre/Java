package Part1;
// 2
public class Operators {
    public static void main(String1[] args){

        

        int num1 = 10;
        int num2 = 20;

        int sum = num1 + num2;
        int diff = num1-num2;
        int product = num1*num2;
        int quotient = num1/num2;
        int remainder = num1% num2;

        System.out.println(quotient);
        System.out.println(remainder);
        
        // increment num1 by 2;
        num1 +=2;

        num2++; // increment

        System.out.println(num2);
        
        int x = 4;
        int postInc = x++;
        int preInc=  ++x;
        System.out.println(postInc);
        System.out.println(preInc);


        // relational op

        int a = 8;
        double b = 9;
         // >= <=


        boolean res1 = a > b;
        boolean res2 = a < b;
        boolean res3 = a == b;
        boolean res4 = a != b;

        System.out.println(res1);
        System.out.println(res2);
        System.out.println(res3);
        System.out.println(res4);
       

        // logical ops
        // ! & | -- btiwise ops  
        // && || -- short circuit

        boolean result = a>b && num1 < num2 ;
        result  = a < b || num1 > num2;
        System.out.println(!result);

        // conditional 

        if(a<b || num1>= num2){
            System.out.println("Hello");
            System.out.println("goodies");
        }
         else System.out.println("Bye");

    }
}
