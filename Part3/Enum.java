package Part3;


enum Status {
    SENT,DELIVERED,READ,FAILED
};
public class Enum {
    public static void main(String[] args){
        Status[] ss = Status.values();

        for(Status s : ss){
            System.out.println(s + " " + s.ordinal());
        }
        Status s = Status.SENT;
        System.out.println(s.getClass().getSuperclass());
        switch(s){
            case SENT: 
                System.out.println("Message sent");
                break;
            case DELIVERED: 
                System.out.println("Message Delivered");
                break;
            case READ: 
                System.out.println("Message Read");
                break;
            case FAILED: 
                System.out.println("Message Failed");
                break;
            default:
                System.out.println("Unknown");
                break;
        }


    }
    
}
