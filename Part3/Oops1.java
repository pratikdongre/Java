
class Calculator{
    int instance_variable = 5;
        public int add(int a,int b){
            int result = a+b;
            System.out.println(a + " " + b);
            return result;
        }
}

class overloading{
    public int add (int a, int b){
        return a+b;
    }
    public int add (int a,int b , int c){
        return a+b+c;


    }

    public double add(double a , double b){
return a+b;
    }


}


public class Oops1 {
 public static void main(String1[] args){
    int num1 = 4,num2 = 5;
    int result = num1 + num2;
    System.out.println(result);
    Calculator cal1 = new Calculator(); 
  

    System.out.println(cal1.add(num1, num2));

    overloading ov1 = new overloading();
    int one = ov1.add(4,5,6);
    System.out.println(one);
}   


}
