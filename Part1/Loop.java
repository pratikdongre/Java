package Part1;
public class Loop {
    // while
    // do while
    // for loop
    public static void main(String[] args){
        whileloop();
        // dowhileLoop();
        // forLoop();
    }

    public static void forLoop(){
        for(int i=1;i<=7;i++)
        {
            // for(int k=0;k<=24;k++){
            //     System.out.println("Day " + i + " Time " + k);
            // }

            System.out.println("Day " +  i);
            for(int k=1;k<=9;k++){
               System.out.println("  " + (k+8) + "-" + (k+9));
            }
        }
    }

    public static void dowhileLoop(){
        int n =5;

      do  {
            System.out.println("hello " + n);
            n--;
        } while(n>5);
    }


    public static void whileloop(){
        int n =3;
        while(n>0){
        System.out.println("HI " + n);

            int j =1;
            while(j<=3){
                System.out.println("Hello "+ j);
                j++;
            }

            n--;


        }
        System.out.println("bye " + n);

    }
}
