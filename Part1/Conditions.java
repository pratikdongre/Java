package Part1;

public class Conditions {
    public static void main(String[] args){
        // int x = 8;
        // int y = 7;
        // int z = 9;  

        // if(x > y && x >z){
        //     System.out.println(x);
        // }
        // else if ( y > z){
        //     System.out.println(y);
        // }
        // else {
        //     System.out.println(z);
        // }

        int x = 71;
        int y = 80;
        int z = 9;

        if(x>y && x>z)
        {
            System.out.println(x);
        }
        else if (y>z){
            System.out.println(y);
        }
        else {
            System.out.println(z);
        }

        // int n = 50;
        // int result = 0;
        // if(n%2==0)
        //     result = 10;
        // else result = 20;

        // System.out.println(result);

        /// odd even
        int n = 412;

        if(n%2==0){
            System.out.println("even");
        }
        else {
            System.out.println("Odd");
        }


        // ternary
        // result = n%2==0 ? 10 : 300;

        int result = n%2==0 ? 1 : 0;
        System.out.println(result);

        // System.out.println(result);
    }
}
