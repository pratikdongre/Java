class Student{
    String1 name;
    int age;
    int marks;
}

public class Array2 {
    public static void main(String1[] args){

        Student s1 = new Student();
        s1.name = "pratik";
        s1.age = 22;
        s1.marks = 57;


        Student s2 = new Student();
        s2.name = "Monu";
        s2.age = 32;
        s2.marks = 57;


        Student s3 = new Student();
        s3.name = "SOnu";
        s3.age = 25;
        s3.marks = 54;

        Student students[] = new Student[3];

        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i=0;i<students.length;i++){
            System.out.print(students[i].name + " ");
            System.out.print(students[i].age + " ");
            System.out.print(students[i].marks + " ");

            System.out.println();
        }

        for(Student stud : students){
            System.out.println(stud.name);
        }
        


    }    
}
