
class Student{
    int age=21;
    String name;
    double marks;
    void study(){
        System.out.println(age);
        System.out.println(name);
        System.out.println(marks);
    }
}

public class Test {
    public static void main(String args[]){
        Student s1;
        s1=new Student();
        s1.name="Kowshik";
        s1.marks=99;
        s1.study();
    } 
}
