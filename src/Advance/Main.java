package Advance;

class Person{
    String name;
    int age;
    String gender;

    Person(String name, int age, String gender){
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    void displayInfo(){
        System.out.println("Name: "+name);
        System.out.println("Age: "+age);
        System.out.println("Gender: " +gender);
    }
}

//child class

class Student extends Person{
    String studentID;
    Student(String name, int age,String gender, String studentID){
        super(name, age, gender);
        this.studentID = studentID;
    }

//    Method Overriding
    @Override
    void displayInfo(){
        System.out.println("Student Information");
        super.displayInfo();
        System.out.println("Student_ID: "+studentID);
    }
}

class Teacher extends Person{
    String subject;
    Teacher(String name, int age,String gender, String subject){
        super(name, age, gender);
        this.subject = subject;
    }
//    Method Overriding
    @Override
    void displayInfo(){
        System.out.println("Teacher Information");
        super.displayInfo();
        System.out.println("Subject: "+subject);

    }

}

public class Main {
    public static void main(String[] args) {
        Person Student = new Student("Va Koemlang", 21, "Male", "B20230948");
        Person Teacher = new Teacher("Un Yean", 56, "Male", "Java Programming");

        Teacher.displayInfo();
        System.out.println("------------");
        Student.displayInfo();
    }

}
