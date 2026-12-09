
public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        student1.name = "Ohm";
        student1.score = 68;

        Student student2 = new Student();
        student2.name = "Flim";
        student2.score = 68;

        Student student3 = new Student();
        student3.name = "Nu";
        student3.score = 68;

        student1.displayInfo();
        student2.displayInfo();
        student3.displayInfo();
    }
}