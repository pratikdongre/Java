package Part3;



class A {
    public void showTheDataWhichBelongsToThisClass(){
        System.out.println("In A show");
    }
}


class B extends A {

    @Override
     public void showTheDataWhichBelongsToThisClass(){
        System.out.println("In B show");
    }   
}

@Deprecated
class C {

}

public class Annotations {
    public static void main(String[] args){
        B obj = new B();
        obj.showTheDataWhichBelongsToThisClass();
    }    
}


