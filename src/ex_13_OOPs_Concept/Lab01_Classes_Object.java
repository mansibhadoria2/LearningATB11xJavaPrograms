package ex_13_OOPs_Concept;

public class Lab01_Classes_Object {
    public static void main(String[] args) {
        Student S1 = new Student();
        // Student --> class // S1 --> Object Reference  // new Student() --> Object creation
        S1.name= "Mansi";
        S1.rollNo=1014;
        S1.percentage= 84.50;

        System.out.println(S1.StudentName());
        S1.StudentDetails();
        System.out.println(S1.StudentPercentage());

        Student s2 = new Student();
        s2.name= "Mivaan";
        System.out.println(s2.name);
    }
}
     class Student{
        int rollNo ;
        String name;
        double percentage;

        public void StudentDetails(){
            System.out.println(rollNo);
            System.out.println("Student studies in class");
        }
        public String StudentName(){
            return ("Hello " +name);
        }
        public double StudentPercentage(){
            return percentage;
        }
}
