 
// class Student{
//     String name;
//     int age;
//     int marks;
// }

// public class Array2 {
//     public static void main(String[] args){

//         Student s1 = new Student();
//         s1.name = "pratik";
//         s1.age = 22;
//         s1.marks = 57;


//         Student s2 = new Student();
//         s2.name = "Monu";
//         s2.age = 32;
//         s2.marks = 57;


//         Student s3 = new Student();
//         s3.name = "SOnu";
//         s3.age = 25;
//         s3.marks = 54;

//         Student students[] = new Student[3];

//         students[0] = s1;
//         students[1] = s2;
//         students[2] = s3;

//         for(int i=0;i<students.length;i++){
//             System.out.print(students[i].name + " ");
//             System.out.print(students[i].age + " ");
//             System.out.print(students[i].marks + " ");

//             System.out.println();
//         }

//         for(Student stud : students){
//             System.out.println(stud.name);
//         }
        


//     }    
// }

class Student{
    int age;
    String name;
    int marks;
}
// Array of Objects 

public class Array2 {
    public static void main(String[] args){

        Student s1 = new Student();
        s1.age = 15;
        s1.name = "Pratik";
        s1.marks = 40;


          Student s2= new Student();
        s2.age = 5;
        s2.name = "Raj";
        s2.marks = 64;

          Student s3 = new Student();
        s3.age = 50;
        s3.name = "Don";
        s3.marks = 867;

        Student students[] = new Student[3];

        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i=0;i<students.length;i++){
            System.out.print(students[i].age + " " + students[i].name + " " + students[i].marks);
            System.out.println();
        }
        

        for(Student s : students){
            System.out.println(s.name);
        }



    }
}