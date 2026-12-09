public class Main {
    public static void main(String [] args){
        Student s1 = new Student();
        s1.name = "Merey";
        s1.age = 17;
        s1.gpa=3.0;
        Student s2 = new Student();
        s2.name = "Tamiris";
        s2.age = 18;
        s2.gpa = 3.5;
        System.out.println("Student 1:");
        System.out.println("Name:" + s1.name);
        System.out.println("Age:" + s1.age);
        System.out.println("Gpa:" + s1.gpa);
        System.out.println();
        System.out.println("Student 2:");
        System.out.println("Name:" + s2.name);
        System.out.println("Age:" + s2.age);
        System.out.println("Gpa:" + s2.gpa);
    }
}