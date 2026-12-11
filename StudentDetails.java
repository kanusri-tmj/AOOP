class Student { 
    int studentId;
    String name;
    int age;

    public Student(int studentId, String name, int age) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Student student1 = new Student(432, "K Anusri", 19);
        Student student2 = new Student(243, "M Sreeya", 18); 
        Student student3 = new Student(432, "K Rithwik", 18); 

        System.out.println("Student Details\n");
        student1.displayDetails();
        student2.displayDetails();
        student3.displayDetails();
    }
}
