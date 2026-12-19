
// class Calculator{
//     int instance_variable = 5;
//         public int add(int a,int b){
//             int result = a+b;
//             System.out.println(a + " " + b);
//             return result;
//         }
// }

// class overloading{
//     public int add (int a, int b){
//         return a+b;
//     }
//     public int add (int a,int b , int c){
//         return a+b+c;


//     }

//     public double add(double a , double b){
// return a+b;
//     }


// }


// public class Oops1 {
//  public static void main(String[] args){
//     int num1 = 4,num2 = 5;
//     int result = num1 + num2;
//     System.out.println(result);
//     Calculator cal1 = new Calculator(); 
  

//     System.out.println(cal1.add(num1, num2));

//     overloading ov1 = new overloading();
//     int one = ov1.add(4,5,6);
//     System.out.println(one);
// }   


// }


class Calculator {
    int instance_variable = 4;

    public int add(int a ,int b ){
        System.out.println("Adding Method Triggered");
        return a+b;
    }
}

class overloading {
    public int add(int n,int m){
        return n+m;
    }
    public int add(int n,int m,int i){
        return n+m+i;
    }
    public double add(double n,int m){
        return n+m;
    }
}


public class Oops1{
    public static void main(String[] args){
        int num1 = 4;
        int num2 = 5;

        // int result = num1 + num2;
        // System.out.println(result);
        Calculator calc = new Calculator();
        int result = calc.add(num1,num2);
        int someval = calc.instance_variable;
        System.out.println(result + " " + someval);

        overloading ol = new overloading();
        int r1 = ol.add(4,5);
        int r2= ol.add(4,5,60);
        double r3 = ol.add(10.5,5);

        System.out.println(r1 + " " + r2 + " " + r3);
    }
}