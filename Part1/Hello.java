package Part1;
class Hello {
    public static void main(String[] args){

        // -- variable 
        // -- literals 
        // -- type conversion and casting 

        // variable is a temporary storage which has a name and value to it
        // strongly typed language which means we need to tell type of value the variable is going to store

        byte a = 1;
        short b  = 2;
        int c = 4;
        long d = 84654;
        
        float e = 5.8f;
        double f = 10.87654;

        char g = 'c';
        boolean h = true;

        // literals
        int num1 = 0b101; // binary literal
        int num2 = 0x7E; // hexadecimal literal
        int num3 = 123; // decimal literal
        int num4 = 10_00_000; // decimal literal with underscores for readability
        double num5 = 12e10; // scientific notation literal
        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num5);


        g++;
        System.out.println(g);


        // type conversion and casting 
        // going smaller to bigger no problem
        // but going bigger to smaller ranger :- we can do casting why is doen by mentioning thee type = (variable_type) value

        
        byte i = 127;
        int j = i;
        System.out.println(i);

        int aa = 12;
        byte bb  = (byte)aa;
        System.err.println(bb);

        int aaa = 129;
        byte bbb = (byte)aaa;
        System.out.println(bbb);

         int aaaa = 257;
        byte bbbb = (byte)aaaa;
        System.out.println(bbbb);

        float ff = 3.14f;
        int ii = (int)ff;
        System.out.println(ii);

        // type promotion 

        byte x = 10;
        byte y = 20;
        int z = x*y;
        System.out.println(z);

        System.out.println("hello world");


    }
}