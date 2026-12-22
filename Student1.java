public class Student1{
    String name ;
    Student1 (String name,int rollNumber, int  marks1, int marks2, int marks3  ){
        System.out.println(name);
          System.out.println(rollNumber);
            System.out.println(marks1);
            System.out.println(marks2);
            System.out.println(marks3);
            int total = marks1 + marks2+ marks3;
             System.out.println(total);

    }
    public static void main(String[] args){
     Student1 student1 = new Student1("Riya", 101, 46, 78, 89);


     //object 2
     Student1 student2 = new Student1("Priya", 102, 89, 69, 83);
   
    }
}