public class Student {
    String name;
    int age;
    double gpa;

    public Student (String name, int age, double gpa){
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }


    public void displayInfo(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
    }
}
