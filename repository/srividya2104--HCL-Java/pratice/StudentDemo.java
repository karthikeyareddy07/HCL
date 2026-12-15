class Student{
String name;
int age;
int marks;

void study(){
System.out.println(name +" student is reading");
}
}

public class StudentDemo{
public static void main(String[] args){
Student s1= new Student();
s1.name="Sri";
s1.age=20;
s1.marks=90;
s1.study();
        System.out.println("Student Details");
        System.out.println("Name: " + s1.name);
        System.out.println("Age: " + s1.age);
        System.out.println("Marks: " + s1.marks);
}
}