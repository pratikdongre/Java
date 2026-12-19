    // array collection of values stored in sequential memory allocations 
class two{
    // public static void twos(){
    //     int arr[][] = new int[3][4];
    //     System.out.println(arr.length);
    //     System.out.println(arr[0].length);

    //     int random  =   (int) (Math.random()*100);
    //     System.out.println(random);
    //     for(int i =0;i<arr.length;i++){
    //         for(int j=0;j<arr[0].length;j++)
    //         {
    //             arr[i][j] = (int) (Math.random()*10);
    //             System.out.print(arr[i][j] + " ");

    //         }
    //         System.out.println();
    //     }
    //         System.out.println();

    //     for(int n[] : arr){
    //         for(int num : n){
    //             System.out.print(num + " ");
    //         }
    //         System.out.println();
    //     }

    //         System.out.println();
           
            
    //     // jagged array
        
    //     int ar[][] = new int[3][];

    //     ar[0] = new int[3];
    //     ar[1] = new int[4];
    //     ar[2] = new int[2];

    //     for(int i=0;i<ar.length;i++){
    //         for(int j=0;j<ar[i].length;j++){
    //             ar[i][j] = (int) (Math.random() * 10);
    //             System.out.print(ar[i][j] + " ");
    //         }
    //         System.out.println();
    //     }
    //         System.out.println();


    //     for(int n[]:ar){
    //         for(int num : n){
    //             System.out.print(num + " ");
    //         }
    //         System.out.println();
    //     }


    // }

    public static void three(){
        int arr[][] = new int[3][4];
        System.out.println(arr.length);
        System.out.println(arr[0].length);

        
        int random = (int) (Math.random()*100);
        System.out.println(random);

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                arr[i][j] = (int) (Math.random()*10);
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();


        for(int nums[] : arr){
            for(int n : nums){
                System.out.print(n+ " ");
            }
            System.out.println();
        }

        System.out.println();

        // jagged array

        int ar[][] = new int[3][];

        ar[0]  = new int[4];
        ar[1] = new int[3];
        ar[2] = new int[2];

        for(int i =0;i<ar.length;i++){
            for(int j=0;j<ar[i].length;j++){
                arr[i][j]= (int) (Math.random()*10);
                System.out.print(arr[i][j] + " ");
            }
System.out.println();
        }

        System.out.println();

        for(int nums[] : ar){
            for(int n : nums){
                System.out.print(n + " ");
            }
            System.out.println();
        }

    }


}

public class Array {
    // public static void one(){
    //     int nums[] = {10,20,30,45};
    //     System.out.println(nums[1]);

    //     int nums1[] = new int[4];
    //     System.out.println(nums1[0]);
    //     nums1[0] = 40;
    //     System.out.println(nums1[0]);


    //     for(int i=0;i<nums.length;i++){
    //         System.out.println("printing num" + nums[i]);
    //     }
    // }

    public static void one(){
        int nums[] = {1,2,3,4};
        System.out.println(nums[1]);

        int nums1[] = new int[4];
        System.out.println(nums1[0]);
        nums1[0] = 4;
        System.out.println(nums1[0]);

        for(int i=0;i<nums.length;i++){
            System.out.println("printing num " + nums[i]);
        }

    }
    public static void main(String[] args){
        // one();

        two.three();
    }
}
